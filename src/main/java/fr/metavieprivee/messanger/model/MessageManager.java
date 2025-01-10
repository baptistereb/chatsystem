package fr.metavieprivee.messanger.model;

import fr.metavieprivee.messanger.Discovery.DiscoverNetworkController;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class MessageManager {

    private static final Logger LOGGER = LogManager.getLogger(MessageManager.class);

    private static final MessageManager INSTANCE = new MessageManager();

    private static ArrayList<Conversation> conversations = new ArrayList<>();

    public static MessageManager getInstance() {
        return INSTANCE;
    }

    private static final List<MessageManager.Observer> observers = new ArrayList<>();

    public interface Observer {
        void updateMessage();
    }

    public static void addObserver(MessageManager.Observer obs) {
        synchronized (observers) {
            observers.add(obs);
        }
    }

    public static Conversation getConversation(User remoteUser) {
        for (Conversation conversation : conversations) {
            if (conversation.getRemoteUser().equals(remoteUser)) {
                return conversation;
            }
        }
        return null;
    }

    public static void addMessage(String message, User sender, User recipient) {
        if (sender == null || recipient == null) {
            LOGGER.error("Cannot add message with null sender or recipient");
            return;
        }
        User remote_user;
        if(ContactManager.getInstance().getMyUser().getID().equals(recipient.getID())) {
            remote_user = sender;                                                           // c'est moi le destinataire
        } else {                                                                            // dans ce cas je suis le sender du msg
            remote_user = recipient;
        }
        Conversation conversation = getConversation(remote_user);
        if(conversation == null) { // si la conv existe pas, la créer
            conversations.add(new Conversation(ContactManager.getInstance().getMyUser(), remote_user));
        }

        Objects.requireNonNull(getConversation(remote_user)).addMessage(new Message(sender, recipient, message));

        synchronized (observers) {
            for (MessageManager.Observer obs : observers) {
                obs.updateMessage();
            }
        }

        LOGGER.debug("Message added to the list");
    }

    public ArrayList<Message> getMessages(User remoteUser) {
        return getConversation(remoteUser).getMessages();
    }

    public static void addMessageFromTCP(String message, String sender_UUID) {
        addMessage(message, ContactManager.getInstance().getUserContact(sender_UUID) , ContactManager.getInstance().getMyUser());
    }
}
