package fr.metavieprivee.messanger.Discovery;

import fr.metavieprivee.messanger.model.ContactManager;
import fr.metavieprivee.messanger.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DiscoverNetworkController extends Thread {
    private static final int port_discovery = 31338;
    private static int port_clavardage;
    private static final String my_uid = UUID.randomUUID().toString();
    private static String my_pseudo = my_uid;
    private static UDPSender Sender;
    private static UDPReceiver Receiver;
    private static final Logger LOGGER = LogManager.getLogger(ModuleLayer.Controller.class);

    // observer
    private static final List<DiscoverNetworkController.Observer> observers = new ArrayList<>();
    public interface Observer {
        void changingPseudo(String reason);
    }
    public void addObserver(DiscoverNetworkController.Observer obs) {
        synchronized (this.observers) {
            this.observers.add(obs);
        }
    }

    public static String getMy_UUID() {
        return my_uid;
    }

    public DiscoverNetworkController(int port_clavardage) throws Exception {
        this.port_clavardage = port_clavardage;
        this.Sender = new UDPSender(this.port_discovery);
        this.Receiver = new UDPReceiver(this.port_discovery);

        this.Receiver.start();
        Thread.sleep(1000);
        this.Sender.broadcastMessage("KNOCK_KNOCK");
        LOGGER.info("Broadcasted KNOCK_KNOCK message to the network");

        ContactGarbageCollector contactGarbageCollector = new ContactGarbageCollector(this.port_discovery, this.my_uid, 2000);
        contactGarbageCollector.start();

        this.Receiver.addObserver((received, origin) -> parseMessage(received, origin.toString()));
    }

    public ContactManager getContactList() {
        return new ContactManager().getInstance();
    }

    public static void askPseudo(String reason) {
        synchronized (observers) {
            for (DiscoverNetworkController.Observer obs : observers) {
                obs.changingPseudo(reason);
            }
        }
    }

    public static void changePseudo(String inputPseudo) throws Exception {
        if (!inputPseudo.matches("^[a-zA-Z0-9]{1,64}$")) {
            LOGGER.info("Invalid pseudo. nickname > 64 characters or containing invalid chars.");
            askPseudo("Invalid pseudo. Choose a nickname ≤ 64 characters, containing only numbers and letters.");
        } else {
            my_pseudo = inputPseudo;
            LOGGER.info("Pseudo set to " + my_pseudo + " and now broadcasting it to the network");
            Sender.broadcastMessage("SCREAM_WHO_AM_I " + port_clavardage + " " + my_uid + " " + my_pseudo);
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
                        User user = new User(pseudo, uuid.toString(),IP, port);
                        try {
                            this.getContactList().addUniqueContact(user);
                            LOGGER.info("New Contact added to the list: " + pseudo);
                        } catch (Exception e) {
                            try {
                                this.Sender.sendMessage("WAIT_A_MINUTE_WHO_ARE_YOU " + pseudo, IP);
                            } catch (Exception e1) {
                                LOGGER.error("Reject : User already known but impossible to send message with the pseudo " + pseudo );                            }
                        }
                    } else {
                        LOGGER.error("Reject : Invalid pseudo " + pseudo);                    }
                } catch (NumberFormatException e) {
                    LOGGER.error("Reject : Port" +port +" is not a valid integer.");
                } catch (IllegalArgumentException e) {
                    LOGGER.error("Reject : UUID"+ uuid + " is not valid.");
                }
            } else {
                LOGGER.error("Reject : Incorrect number of parameters in message. You provided " + parts.length + " parameters and we need 4");
            }
        } else if(parts[0].equalsIgnoreCase("WAIT_A_MINUTE_WHO_ARE_YOU")) {
            if (parts[1].equalsIgnoreCase(this.my_pseudo)) {
                LOGGER.error("Reject : User" +parts[1] + "already known.");
                try {
                    this.askPseudo("The pseudonyme is actually already use by another user on the network.");
                }
                catch (Exception e) {
                  LOGGER.error("Reject : Impossible to ask for a pseudo.  we have an error: " + e);
                    System.exit(1);
                }
            }
        } else if(parts[0].equalsIgnoreCase("KNOCK_KNOCK")) {
            try {
                this.Sender.sendMessage("SCREAM_WHO_AM_I "+this.port_clavardage+" "+this.my_uid+" "+this.my_pseudo, IP);
                LOGGER.info("Recieved a KNOCK_KNOCK message from " + IP + " and sent a SCREAM_WHO_AM_I message");
            } catch (Exception e) {
                LOGGER.error("Reject : Impossible to send SCREAM_WHO_AM_I message to " + IP+ "with the error " + e);
                System.exit(1);
            }
        }  else if(parts[0].equalsIgnoreCase("STILL_ALIVE")) {
            try {
                String recieverUid = parts[1];
                if (this.getContactList().getUserContact(recieverUid)==null) {
                    this.Sender.sendMessage("KNOCK_KNOCK", IP);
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
}