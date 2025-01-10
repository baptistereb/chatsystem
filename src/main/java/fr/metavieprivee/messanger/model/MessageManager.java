package fr.metavieprivee.messanger.model;

import fr.metavieprivee.messanger.Discovery.DiscoverNetworkController;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;

public class MessageManager {

    private static final Logger LOGGER = LogManager.getLogger(MessageManager.class);

    private static final MessageManager INSTANCE = new MessageManager();

    private static ArrayList<Message> messages = new ArrayList<>();

    public static MessageManager getInstance() {
        return INSTANCE;
    }

    public static void addMessage(String message, User sender, User recipient) {
        if (sender == null || recipient == null) {
            LOGGER.error("Cannot add message with null sender or recipient");
            return;
        }
        messages.add(new Message(sender, recipient, message));
        LOGGER.debug("Message added to the list");
    }

    public ArrayList<Message> getMessages() {
        if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("Messages list returned");
            for (Message message : messages) {
                if (message.getSender() != null && message.getSender().getUsername() != null) {
                    LOGGER.debug(message.getSender().getUsername() + " : " + message.getContent());
                } else {
                    LOGGER.warn("Message with null sender found");
                }
            }
        }
        return messages;
    }

    public static void addMessageFromTCP(String message, String sender_UUID) {
        addMessage(message, ContactManager.getInstance().getUserContact(sender_UUID) , ContactManager.getInstance().getMyUser());
        System.out.println(sender_UUID);
    }
}
