package fr.metavieprivee.messanger.model;

import java.util.ArrayList;

public class Conversation {
    private final User my_user;
    private final User remote_user;
    private final static ArrayList<Message> messages = new ArrayList<>();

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

    public void addMessage(Message message) {
        messages.add(message);
    }

    @Override
    public String toString() {
        String out = "-----------------------------------------------------------\n";
        out += "Conversation between " + my_user.getUsername() + " and " + remote_user.getUsername() + "\n";
        out += "-----------------------------------------------------------\n";
        out += "Sender  |   Recipient   |   Content\n";
        out += "-----------------------------------------------------------\n";
        for (Message message : messages) {
            out += message.getSender().getUsername() + " | " + message.getRecipient().getUsername() + " | " + message.getContent() + "\n";
        }
        out += "-----------------------------------------------------------\n";

        return out;
    }
}
