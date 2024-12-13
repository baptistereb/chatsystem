package fr.metavieprivee.messanger.data;

public class AlreadyTakenUsernameException extends Exception {
    public AlreadyTakenUsernameException(String message) {
        super(message);
    }
}
