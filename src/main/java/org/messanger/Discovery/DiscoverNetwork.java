package org.messanger.Discovery;

import org.messanger.data.ContactManager;

import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.Scanner;

public class DiscoverNetwork {
    private final int port_discovery_emission = 31337;
    private final int port_discovery_reception = 31338;
    private final int port_clavardage_reception = 31415;
    private final String my_uid = UUID.randomUUID().toString();
    private String my_pseudo = my_uid;
    private UDPSender Sender;
    private UDPReceiver Receiver;
    private boolean isAskingPseudo = false;
    private CountDownLatch latch;  // Compteur pour synchroniser

    public DiscoverNetwork(CountDownLatch latch) throws Exception {
        this.latch = latch;
        ContactManager contactList = new ContactManager();
        Sender = new UDPSender(port_discovery_emission);
        this.Receiver = new UDPReceiver(this.port_discovery_reception, this.port_clavardage_reception, contactList, this.Sender, this);
        this.Receiver.start();

        askPseudo();  // Demander le pseudo avant de continuer
        this.Sender.broadcastMessage("KNOCK_KNOCK", this.port_discovery_reception);

        ContactGarbageCollector contactGarbageCollector = new ContactGarbageCollector(this, this.my_uid, 2000);
        contactGarbageCollector.start();
    }

    public synchronized void askPseudo() throws Exception {
        if (isAskingPseudo) {
            return;  // Ne pas demander si déjà en cours
        }

        isAskingPseudo = true;
        Scanner reader = new Scanner(System.in);

        while (true) {
            System.out.print("Choose a pseudo: ");
            String inputPseudo = reader.nextLine();

            // Validation du pseudo
            if (!inputPseudo.matches("^[a-zA-Z0-9]{1,64}$")) {
                System.out.println("Invalid pseudo. Choose a shorter nickname (≤ 64 characters), containing only numbers and letters.");
                continue;  // Demander un nouveau pseudo si invalide
            }

            // Diffuser un message avec le pseudo
            this.Sender.broadcastMessage("SCREAM_WHO_AM_I " + this.port_clavardage_reception + " " + this.my_uid + " " + inputPseudo, this.port_discovery_reception);

            // Attendre une réponse ou un rejet
            long timeout = 10;  // Timeout de 10 secondes pour vérifier la réponse
            boolean waitForResponse = true;

            long startTime = System.currentTimeMillis();
            while (waitForResponse) {
                Thread.sleep(100);  // Attendre un court instant pour ne pas bloquer
                if (Receiver.isMessageReceived()) {
                    System.out.println("Reject: Received invalid response.");
                    break;  // Si rejet reçu, sortir de la boucle
                }

                if (System.currentTimeMillis() - startTime > timeout * 1000) {
                    System.out.println("No rejection received. Proceeding with pseudo.");
                    break;  // Si pas de rejet, continuer
                }
            }

            // Si rejet reçu ou pas de rejet (timeout), recommencer ou valider le pseudo
            if (Receiver.isMessageReceived()) {
                Receiver.resetMessageReceived();
                continue;  // Si rejet, recommencer le choix du pseudo
            }

            // Affecter le pseudo valide et sortir de la boucle
            this.my_pseudo = inputPseudo;
            System.out.println("Proceeding with pseudo: " + this.my_pseudo);
            break;
        }

        isAskingPseudo = false;
        latch.countDown();  // Décrémenter le latch pour signaler que le pseudo est prêt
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

    public ContactManager getContactList() {
        return Receiver.getContactList();
    }
}
