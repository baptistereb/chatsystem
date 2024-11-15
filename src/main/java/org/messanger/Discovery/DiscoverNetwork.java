package org.messanger.Discovery;

import org.messanger.data.ContactManager;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.UUID;

public class DiscoverNetwork extends Thread {
    private final int port_discovery_emission = 31337;
    private final int port_discovery_reception = 31338;
    private final int port_clavardage_reception = 31415;
    private final String my_uid = UUID.randomUUID().toString();
    private String my_pseudo = my_uid;
    private UDPSender Sender;
    private UDPReceiver Receiver;
    private boolean isAskingPseudo = false;


    public DiscoverNetwork() throws Exception {

        ContactManager contactList = new ContactManager();
        Sender = new UDPSender(port_discovery_emission);

        this.Receiver = new UDPReceiver(this.port_discovery_reception, this.port_clavardage_reception, contactList, this.Sender, this);
        this.Receiver.start();

        askPseudo();
        this.Sender.broadcastMessage("KNOCK_KNOCK", this.port_discovery_reception);

        ContactGarbageCollector contactGarbageCollector = new ContactGarbageCollector(this, this.my_uid, 2000);
        contactGarbageCollector.start();
    }

    public ContactManager getContactList() {
        return Receiver.getContactList();
    }

    public synchronized void askPseudo() throws Exception {
        if (isAskingPseudo) {
            System.out.println("askPseudo already in progress. Skipping.");
            return; // Si askPseudo est déjà en cours, on sort sans rien faire
        }

        isAskingPseudo = true; // Indiquer que askPseudo est en cours
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        while (true) {
            System.out.print("Choose a pseudo: ");
            String inputPseudo = reader.readLine();

            // Validation du pseudo
            if (!inputPseudo.matches("^[a-zA-Z0-9]{1,64}$")) {
                System.out.println("Invalid pseudo. Choose a shorter nickname (≤ 64 characters), containing only numbers and letters.");
                continue; // Demander à nouveau le pseudo si invalide
            }

            this.my_pseudo = inputPseudo;

            // Diffuser un message avec le pseudo
            this.Sender.broadcastMessage("SCREAM_WHO_AM_I " + this.port_clavardage_reception + " " + this.my_uid + " " + this.my_pseudo, this.port_discovery_reception);

            long timeout = System.currentTimeMillis() + 3000;  // 10 secondes de délai
            boolean waitForResponse = true;  // Attente active

            while (waitForResponse && System.currentTimeMillis() < timeout) {
                Thread.sleep(100);  // Attendre un court instant pour éviter de bloquer le thread principal
                if (!Receiver.isMessageReceived()) {
                    continue;
                } else {
                    Receiver.resetMessageReceived();
                    System.out.println("Reject: Received invalid response.");
                    waitForResponse = false;  // Arrêter d'attendre si le message de rejet est reçu
                    break;
                }
            }

            if (waitForResponse) {
                System.out.println("No rejection received. Proceeding with pseudo.");
                break;  // Sortir de la boucle si aucun rejet n'est reçu dans les 10 secondes
            } else {
                System.out.println("Rejection received. Retrying...");
                continue;  // Recommencer la demande de pseudo si rejeté
            }
        }

        isAskingPseudo = false; // Réinitialiser l'indicateur lorsque askPseudo est terminé
    }



    public String getMyPseudo() {
        return this.my_pseudo;
    }

    public String getUUID() {
        return this.my_uid;
    }

    public int getPort_discovery_reception() {
        return this.port_discovery_reception;
    }

    public UDPSender getSender() {
        return Sender;
    }
}