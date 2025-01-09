package fr.metavieprivee.messanger.model;

import fr.metavieprivee.messanger.Discovery.DiscoverNetworkController;

import java.util.ArrayList;

public class MessageManager {

    private static final MessageManager INSTANCE = new MessageManager();

    private static ArrayList<Message> messages = new ArrayList<>();

    public static MessageManager getInstance() {
        return INSTANCE;
    }

    public static void addMessage(String message, User sender, User recipient) {
        messages.add(new Message(sender,recipient,message));
    }

    public ArrayList<Message> getMessages() {
        return messages;
    }

    public static void addMessageFromTCP(String message) {
        //TODO : logger ça :  System.out.println(splitString(message).getUuid() + " yy " + splitString(message).getMessage());
        ContactManager contactManager = new ContactManager();
        User sender = contactManager.getUserContact(splitString(message).getUuid());            // user : la personne qui me parle
        User recipient = contactManager.getUserContact(DiscoverNetworkController.getMy_UUID()); // user : moi
        addMessage(splitString(message).getMessage(), sender, recipient);
    }

    public static SplitResult splitString(String input) {
        // TODO : renvoyer une erreur si pas le bon format "uuid::message"
        String uuid = input.length() > 36 ? input.substring(0, 36) : input;
        String message = input.length() > 36 ? input.substring(38) : "";

        return new SplitResult(uuid, message);
    }

    public static class SplitResult {
        private final String uuid;
        private final String message;

        public SplitResult(String uuid, String message) {
            this.uuid = uuid;
            this.message = message;
        }
        public String getUuid() { return uuid; }
        public String getMessage() { return message; }
    }
}
