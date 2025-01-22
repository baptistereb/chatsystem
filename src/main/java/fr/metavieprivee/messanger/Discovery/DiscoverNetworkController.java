package fr.metavieprivee.messanger.Discovery;

import fr.metavieprivee.messanger.model.ContactManager;
import fr.metavieprivee.messanger.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import fr.metavieprivee.messanger.view.TranslationManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DiscoverNetworkController extends Thread {
    private static final int port_discovery = 31338;
    private static int port_clavardage;
    private static final String my_uid = UUID.randomUUID().toString();
    private static String my_pseudo = my_uid;
    private static UDPSender Sender;
    public static UDPReceiver Receiver;
    private static final Logger LOGGER = LogManager.getLogger(DiscoverNetworkController.class);

    // observer
    private static final List<DiscoverNetworkController.Observer> observers = new ArrayList<>();
    public interface Observer {
        void changingPseudo(String reason);
    }
    public void addObserver(DiscoverNetworkController.Observer obs) {
        synchronized (observers) {
            observers.add(obs);
        }
    }

    public static String getMy_UUID() {
        return my_uid;
    }

    public DiscoverNetworkController(int port_clavardage) throws Exception {
        DiscoverNetworkController.port_clavardage = port_clavardage;
        Sender = new UDPSender(port_discovery);
        Receiver = new UDPReceiver(port_discovery);

        Receiver.start();
        Thread.sleep(1000);
        Sender.broadcastMessage("KNOCK_KNOCK");
        LOGGER.trace("Broadcast KNOCK_KNOCK message to the network");

        ContactGarbageCollector contactGarbageCollector = new ContactGarbageCollector(port_discovery, my_uid, 2000);
        contactGarbageCollector.start();

        Receiver.addObserver((received, origin) -> parseMessage(received, origin.toString()));
    }

    public ContactManager getContactList() {
        new ContactManager();
        return ContactManager.getInstance();
    }

    public static void askPseudo(String reason) {
        synchronized (observers) {
            for (DiscoverNetworkController.Observer obs : observers) {
                obs.changingPseudo(reason);
            }
        }
    }

    public static String getPseudo() {
        return my_pseudo;
    }

    public static void changePseudo(String inputPseudo) throws Exception {
        if (!inputPseudo.matches("^[a-zA-Z0-9]{1,64}$")) {
            LOGGER.error("Invalid pseudo. nickname > 64 characters or containing invalid chars.");
            askPseudo(TranslationManager.getTranslation("pseudo_error"));
        } else {
            my_pseudo = inputPseudo;
            LOGGER.trace("Pseudo set to {} and now broadcasting it to the network", my_pseudo);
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
                            LOGGER.info("New Contact added to the list: {}", pseudo);
                        } catch (Exception e) {
                            try {
                                Sender.sendMessage("WAIT_A_MINUTE_WHO_ARE_YOU " + pseudo, IP);
                            } catch (Exception e1) {
                                LOGGER.error("Reject : User already known but impossible to send message with the pseudo {}", pseudo);                            }
                        }
                    } else {
                        LOGGER.error("Reject : Invalid pseudo {}", pseudo);                    }
                } catch (NumberFormatException e) {
                    LOGGER.error("Reject : Port{} is not a valid integer.", port);
                } catch (IllegalArgumentException e) {
                    LOGGER.error("Reject : UUID{} is not valid.", uuid);
                }
            } else {
                LOGGER.error("Reject : Incorrect number of parameters in message. You provided {} parameters and we need 4", parts.length);
            }
        } else if(parts[0].equalsIgnoreCase("WAIT_A_MINUTE_WHO_ARE_YOU")) {
            if (parts[1].equalsIgnoreCase(my_pseudo)) {
                LOGGER.error("Reject : User{}already known.", parts[1]);
                try {
                    askPseudo(TranslationManager.getTranslation("pseudo_already_taken"));
                }
                catch (Exception e) {
                    LOGGER.error("Reject : Impossible to ask for a pseudo.  we have an error: {}", String.valueOf(e));
                    System.exit(1);
                }
            }
        } else if(parts[0].equalsIgnoreCase("KNOCK_KNOCK")) {
            try {
                Sender.sendMessage("SCREAM_WHO_AM_I "+ port_clavardage+" "+ my_uid+" "+ my_pseudo, IP);
                LOGGER.trace("Received a KNOCK_KNOCK message from {} and sent a SCREAM_WHO_AM_I message", IP);
            } catch (Exception e) {
                LOGGER.error("Reject : Impossible to send SCREAM_WHO_AM_I message to {}with the error {}", IP, e);
                System.exit(1);
            }
        }  else if(parts[0].equalsIgnoreCase("STILL_ALIVE")) {
            try {
                String receiverUid = parts[1];
                if (this.getContactList().getUserContact(receiverUid)==null) {
                    Sender.sendMessage("KNOCK_KNOCK", IP);
                    LOGGER.trace("Received a STILL_ALIVE message from an unknown user {} and sent a KNOCK_KNOCK message", receiverUid);
                }else{
                    this.getContactList().updateTTL(receiverUid);
                    LOGGER.trace("Received a STILL_ALIVE message from a known user {} and updated TTL", receiverUid);
                }

            } catch (Exception e) {
                LOGGER.error("Reject : Impossible to send KNOCK_KNOCK message to {}with the error {}", IP, e);
                System.exit(1);
            }
        } else{
            LOGGER.error("Reject : Message not recognized");
        }
    }
}