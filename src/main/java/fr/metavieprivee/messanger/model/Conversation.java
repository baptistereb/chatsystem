package fr.metavieprivee.messanger.model;

import java.util.ArrayList;

public class Conversation {
    private final User my_user;
    private final User remote_user;
    private final ArrayList<Message> messages = new ArrayList<>();

    public Conversation(User _me, User _remote_user) {
        this.my_user = _me;
        this.remote_user = _remote_user;
    }

    public User getRemoteUser() {
        return remote_user;
    }

    public User getMe() {
        return my_user;
    }

    public ArrayList<Message> getMessages() {
        return messages;
    }

    private boolean conversationRead = true;

    public synchronized boolean isConversationRead() {
        return conversationRead;
    }

    public synchronized void setConversationRead(boolean _conversationRead) {
        conversationRead = _conversationRead;
    }

    public void addMessage(Message message) {
        messages.add(message);
    }

    @Override
    public String toString() {
        StringBuilder out = new StringBuilder("-----------------------------------------------------------\n");
        out.append("Conversation between ").append(my_user.getUsername()).append(" and ").append(remote_user.getUsername()).append("\n");
        out.append("-----------------------------------------------------------\n");
        out.append("Sender  |   Recipient   |   Content\n");
        out.append("-----------------------------------------------------------\n");
        for (Message message : messages) {
            out.append(message.getSender().getUsername()).append(" | ").append(message.getRecipient().getUsername()).append(" | ").append(message.getContent()).append("\n");
        }
        out.append("-----------------------------------------------------------\n");

        return out.toString();
    }
}
