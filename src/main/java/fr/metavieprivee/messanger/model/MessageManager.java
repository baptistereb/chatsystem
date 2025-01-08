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

    public static void addMessageFromTCP(String message) {
        //TODO : logger ça :  System.out.println(splitString(message).getUuid() + " yy " + splitString(message).getMessage());
        // TODO faire l'utilisateur a partir du parsing : addMessage()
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
