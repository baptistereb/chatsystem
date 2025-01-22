package fr.metavieprivee.messanger.model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class MessageManager {

    private static final Logger LOGGER = LogManager.getLogger(MessageManager.class);

    private static final MessageManager INSTANCE = new MessageManager();

    private static final ArrayList<Conversation> conversations = new ArrayList<>();

    public synchronized static MessageManager getInstance() {
        return INSTANCE;
    }

    private static final List<MessageManager.Observer> observers = new ArrayList<>();

    public interface Observer {
        void updateMessage(Message msg);
    }

    public synchronized static boolean isConversationRead(User remote) {
        Conversation conv = getConversation(remote);
        return conv.isConversationRead();
    }

    public synchronized static void addObserver(MessageManager.Observer obs) {
        synchronized (observers) {
            observers.add(obs);
        }
    }

    public synchronized static Conversation getConversation(User remoteUser) {
        for (Conversation conversation : conversations) {
            if (conversation.getRemoteUser().equals(remoteUser)) {
                return conversation; // la conv existe on la renvoie
            }
        }
        // la conv existe pas faut la créer
        Conversation conversation = new Conversation(ContactManager.getInstance().getMyUser(), remoteUser);
        conversations.add(conversation);

        return conversation;
    }

    public synchronized static void addMessage(String message, User sender, User recipient) {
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
        Message newMessage = new Message(sender, recipient, message);

        Objects.requireNonNull(getConversation(remote_user)).addMessage(newMessage);

        if(recipient == ContactManager.getInstance().getMyUser()) {
            Objects.requireNonNull(getConversation(remote_user)).setConversationRead(false); // la conversation passe en non lu
        }

        synchronized (observers) {
            for (MessageManager.Observer obs : observers) {
                obs.updateMessage(newMessage);
            }
        }

        LOGGER.debug("Message added to the list");
    }

    public synchronized ArrayList<Message> getMessages(User remoteUser) {
        return Objects.requireNonNull(getConversation(remoteUser)).getMessages();
    }

    public synchronized static void addMessageFromTCP(String message, String sender_UUID) {
        addMessage(message, ContactManager.getInstance().getUserContact(sender_UUID) , ContactManager.getInstance().getMyUser());
    }

    @Override
    public String toString() {
        StringBuilder out = new StringBuilder();
        for (Conversation conversation : conversations) {
            out.append(conversation.toString()).append("\n\n");
        }
        return out.toString();
    }
}
