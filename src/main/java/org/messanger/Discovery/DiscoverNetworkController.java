package org.messanger.Discovery;
import org.messanger.data.ContactManager;
import org.messanger.data.User;

import java.util.concurrent.locks.ReentrantLock;
import java.util.Scanner;
import java.util.UUID;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DiscoverNetworkController extends Thread {
    private final int port_discovery_emission = 31337;
    private final int port_discovery_reception = 31338;
    private final int port_clavardage_reception = 31415;
    private final String my_uid = UUID.randomUUID().toString();
    private String my_pseudo = my_uid;
    private UDPSender Sender;
    private UDPReceiver Receiver;
    private final ReentrantLock askPseudoLock = new ReentrantLock();

    private static final Logger LOGGER = LogManager.getLogger(ModuleLayer.Controller.class);


    public DiscoverNetworkController() throws Exception {
        this.Sender = new UDPSender(port_discovery_emission);

        this.Receiver = new UDPReceiver(this.port_discovery_reception);

        this.Receiver.start();
        Thread.sleep(1000);
        this.Sender.broadcastMessage("KNOCK_KNOCK", this.port_discovery_reception);
        LOGGER.info("Broadcasted KNOCK_KNOCK message to the network");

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
                LOGGER.info("Pseudo set to " + this.my_pseudo + " and now broadcasting it to the network");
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
                int port = Integer.parseInt(parts[1]);
                UUID uuid = UUID.fromString(parts[2]);
                String pseudo = parts[3];
                try {
                    if (!pseudo.isEmpty()) {
                        User user = new User(pseudo, uuid.toString(),IP, this.port_discovery_reception);
                        try {
                            this.getContactList().addUniqueContact(user);
                            LOGGER.info("New Contact added to the list: " + pseudo);
                        } catch (Exception e) {
                            try {
                                this.Sender.sendMessage("WAIT_A_MINUTE_WHO_ARE_YOU " + pseudo, IP, this.port_discovery_reception);
                            } catch (Exception e1) {
                               LOGGER.error("Reject : User already known but impossible to send message with the pseudo " + pseudo );
                            }
                        }
                    } else {
                        LOGGER.error("Reject : Invalid pseudo " + pseudo);
                    }
                } catch (NumberFormatException e) {
                   LOGGER.error("Reject : Port" +port +" is not a valid integer.");
                } catch (IllegalArgumentException e) {
                    LOGGER.error("Reject : UUID"+ uuid + " is not valid.");
                }
            } else {
                LOGGER.error("Reject : Incorrect number of parameters in message. You provided " + parts.length + " parameters and we need 4");
            }
        } else if(parts[0].equalsIgnoreCase("WAIT_A_MINUTE_WHO_ARE_YOU")) {
            if (parts[1].equalsIgnoreCase(this.getMyPseudo())) {
              LOGGER.error("Reject : User" +parts[1] + "already known.");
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
                LOGGER.info("Recieved a KNOCK_KNOCK message from " + IP + " and sent a SCREAM_WHO_AM_I message");
            } catch (Exception e) {
                LOGGER.error("Reject : Impossible to send SCREAM_WHO_AM_I message to " + IP+ "with the error " + e);
                System.exit(1);
            }
        }  else if(parts[0].equalsIgnoreCase("STILL_ALIVE")) {
            try {
                String recieverUid = parts[1];
                if (this.getContactList().getUserContact(recieverUid)==null) {
                    this.Sender.sendMessage("KNOCK_KNOCK", IP, this.port_discovery_reception);
                    LOGGER.info("Recieved a STILL_ALIVE message from an unknown user " + recieverUid + " and sent a KNOCK_KNOCK message");
                }else{
                    this.getContactList().updateTTL(recieverUid);
                    LOGGER.info("Recieved a STILL_ALIVE message from a known user " + recieverUid + " and updated TTL");
                }

            } catch (Exception e) {
                LOGGER.error("Reject : Impossible to send KNOCK_KNOCK message to " + IP+ "with the error " + e);
                System.exit(1);
            }
        } else{
            LOGGER.error("Reject : Message not recognized");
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