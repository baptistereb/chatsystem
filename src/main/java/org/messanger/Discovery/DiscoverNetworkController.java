package org.messanger.Discovery;
import org.messanger.data.ContactManager;
import org.messanger.data.User;

import java.util.concurrent.locks.ReentrantLock;
import java.util.Scanner;
import java.util.UUID;

public class DiscoverNetworkController extends Thread {
    private final int port_discovery_emission = 31337;
    private final int port_discovery_reception = 31338;
    private final int port_clavardage_reception = 31415;
    private final String my_uid = UUID.randomUUID().toString();
    private String my_pseudo = my_uid;
    private UDPSender Sender;
    private UDPReceiver Receiver;
    private final ReentrantLock askPseudoLock = new ReentrantLock();

    public DiscoverNetworkController() throws Exception {
        this.Sender = new UDPSender(port_discovery_emission);

        this.Receiver = new UDPReceiver(this.port_discovery_reception);

        this.Receiver.start();
        Thread.sleep(1000);
        this.Sender.broadcastMessage("KNOCK_KNOCK", this.port_discovery_reception);

        askPseudo();

        ContactGarbageCollector contactGarbageCollector = new ContactGarbageCollector(this, this.my_uid, 2000);
        contactGarbageCollector.start();

        this.Receiver.addObserver((received, origin) -> parseMessage(received, origin.toString()));
    }

    public ContactManager getContactList() {
        return new ContactManager().getInstance();
    }

    public void askPseudo() throws Exception {
        askPseudoLock.lock();
        try {
            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.print("Choose a pseudo: ");
                String inputPseudo = scanner.nextLine();

                if (!inputPseudo.matches("^[a-zA-Z0-9]{1,64}$")) {
                    System.out.println("Invalid pseudo. Choose a nickname ≤ 64 characters, containing only numbers and letters.");
                    continue;
                }

                this.my_pseudo = inputPseudo;
                this.Sender.broadcastMessage(
                        "SCREAM_WHO_AM_I " + this.port_clavardage_reception + " " + this.my_uid + " " + this.my_pseudo,
                        this.port_discovery_reception
                );
                break;
            }
        } finally {
            askPseudoLock.unlock();
        }
    }

    public void parseMessage(String message, String IP) {
        String[] parts = message.split(" ");

        if(IP.charAt(0)=='/') {
            IP = IP.substring(1);
        }

        if (parts[0].equalsIgnoreCase("SCREAM_WHO_AM_I")) {
            if (parts.length == 4) {
                try {
                    int port = Integer.parseInt(parts[1]);
                    UUID uuid = UUID.fromString(parts[2]);
                    String pseudo = parts[3];
                    if (!pseudo.isEmpty()) {
                        User user = new User(pseudo, uuid.toString(),IP, this.port_discovery_reception);
                        try {
                            this.getContactList().addUniqueContact(user);
                        } catch (Exception e) {
                            try {
                                this.Sender.sendMessage("WAIT_A_MINUTE_WHO_ARE_YOU " + pseudo, IP, this.port_discovery_reception);
                            } catch (Exception e1) {
                                System.out.println("Reject : User already known but impossible to send message.");
                            }
                        }
                    } else {
                        System.out.println("Reject : Invalid pseudo.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Reject : Port is not a valid integer.");
                } catch (IllegalArgumentException e) {
                    System.out.println("Reject : UUID is not valid.");
                }
            } else {
                System.out.println("Reject : Incorrect number of parameters in message.");
            }
        } else if(parts[0].equalsIgnoreCase("WAIT_A_MINUTE_WHO_ARE_YOU")) {
            if (parts[1].equalsIgnoreCase(this.getMyPseudo())) {
                System.out.println("Reject : User already known.");
                try {
                    this.askPseudo();
                }
                catch (Exception e) {
                    System.err.println(e);
                    System.exit(1);
                }
            }
        } else if(parts[0].equalsIgnoreCase("KNOCK_KNOCK")) {
            try {
                this.Sender.sendMessage("SCREAM_WHO_AM_I "+this.port_clavardage_reception+" "+this.getUUID()+" "+this.getMyPseudo(), IP, this.port_discovery_reception);
            } catch (Exception e) {
                System.err.println(e);
                System.exit(1);
            }
        }  else if(parts[0].equalsIgnoreCase("STILL_ALIVE")) {
            try {
                String recieverUid = parts[1];
                if (this.getContactList().getUserContact(recieverUid)==null) {
                    this.Sender.sendMessage("KNOCK_KNOCK", IP, this.port_discovery_reception);
                }else{
                    this.getContactList().updateTTL(recieverUid);
                }

            } catch (Exception e) {
                System.err.println(e);
                System.exit(1);
            }
        } else{
            System.out.println("Reject : Message not recognized");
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