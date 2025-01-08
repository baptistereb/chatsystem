package fr.metavieprivee.messanger.model;

import java.util.ArrayList;

public class MessageManager {

    private static final MessageManager INSTANCE = new MessageManager();

    private ArrayList<Message> messages = new ArrayList<>();

    public static MessageManager getInstance() {
        return INSTANCE;
    }

    public void addMessage(String message, User sender, User recipient) {
        messages.add(new Message(sender,recipient,message));
    }

    public ArrayList<Message> getMessages() {
        return messages;
    }

}
