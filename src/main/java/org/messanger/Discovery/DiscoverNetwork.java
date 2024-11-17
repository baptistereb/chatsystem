package org.messanger.Discovery;
import org.messanger.data.ContactManager;
import java.util.concurrent.locks.ReentrantLock;
import java.util.Scanner;
import java.util.UUID;

public class DiscoverNetwork extends Thread {
    private final int port_discovery_emission = 31337;
    private final int port_discovery_reception = 31338;
    private final int port_clavardage_reception = 31415;
    private final String my_uid = UUID.randomUUID().toString();
    private String my_pseudo = my_uid;
    private UDPSender Sender;
    private UDPReceiver Receiver;
    private final ReentrantLock askPseudoLock = new ReentrantLock();

    public DiscoverNetwork() throws Exception {
        ContactManager contactList = new ContactManager();
        this.Sender = new UDPSender(port_discovery_emission);

        this.Receiver = new UDPReceiver(this.port_discovery_reception, this.port_clavardage_reception, contactList, this.Sender, this);

        this.Receiver.start();
        Thread.sleep(1000);
        this.Sender.broadcastMessage("KNOCK_KNOCK", this.port_discovery_reception);


        askPseudo();




        //ContactGarbageCollector contactGarbageCollector = new ContactGarbageCollector(this, this.my_uid, 2000);
        //contactGarbageCollector.start();
    }

    public ContactManager getContactList() {
        return this.Receiver.getContactList();
    }


        public void askPseudo() throws Exception {
            // Acquisition du verrou (bloquant si un autre thread est en cours)
            askPseudoLock.lock();
            try {
                Scanner scanner = new Scanner(System.in);

                while (true) {
                    System.out.print("Choose a pseudo: ");
                    String inputPseudo = scanner.nextLine();

                    if (!inputPseudo.matches("^[a-zA-Z0-9]{1,64}$")) {
                        System.out.println("Invalid pseudo. Choose a nickname ≤ 64 characters, containing only numbers and letters.");
                        continue; // Redemande immédiatement un pseudo.
                    }

                    // Pseudo valide.
                    this.my_pseudo = inputPseudo;
                    this.Sender.broadcastMessage(
                            "SCREAM_WHO_AM_I " + this.port_clavardage_reception + " " + this.my_uid + " " + this.my_pseudo,
                            this.port_discovery_reception
                    );
                    break; // Quitte la boucle une fois un pseudo valide reçu (pas forcément validé par le rzo).
                }
            } finally {
                // Libération du verrou pour permettre à un autre thread de continuer
                askPseudoLock.unlock();
            }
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
        return this.Sender;
    }
}