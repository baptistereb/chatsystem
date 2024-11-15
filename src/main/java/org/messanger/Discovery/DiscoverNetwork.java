package org.messanger.Discovery;
import org.messanger.Interface.CommandInterface;
import org.messanger.data.ContactManager;

import java.util.Scanner;
import java.util.UUID;

public class DiscoverNetwork extends Thread {
    private final int port_discovery_emission = 31337;
    private final int port_discovery_reception = 31338;
    private final int port_clavardage_reception = 31415;
    private final String my_uid = UUID.randomUUID().toString();
    private String my_pseudo = "yo";
    private UDPSender Sender;
    private UDPReceiver Receiver;

    public DiscoverNetwork() throws Exception {
        ContactManager contactList = new ContactManager();
        Sender = new UDPSender(port_discovery_emission);
        Receiver = new UDPReceiver(port_discovery_reception, port_clavardage_reception, contactList, Sender, this);

        Receiver.start();

        askPseudo();
        Sender.broadcastMessage("KNOCK_KNOCK", port_discovery_reception);

    }

    public ContactManager getContactList() {
        return Receiver.getContactList();
    }

    public void askPseudo() throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Choisissez un pseudo : ");
        String inputPseudo = scanner.nextLine();

        if (!inputPseudo.matches("^[a-zA-Z0-9]+$")) {
            System.out.println("Pseudo invalide ! Assurez-vous qu'il ne contient que des lettres et des chiffres sans espace.");
            askPseudo();
            return;
        }

        this.my_pseudo = inputPseudo;
        Sender.broadcastMessage("SCREAM_WHO_AM_I "+port_clavardage_reception+" "+my_uid+" "+my_pseudo, port_discovery_reception);
    }

    public String getMyPseudo() {
        return my_pseudo;
    }

    public String getUUID() {
        return my_uid;
    }


}