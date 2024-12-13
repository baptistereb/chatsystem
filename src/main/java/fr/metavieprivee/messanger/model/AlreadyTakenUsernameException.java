package fr.metavieprivee.messanger.model;

public class AlreadyTakenUsernameException extends Exception {
    public AlreadyTakenUsernameException(String message) {
        super(message);
    }
}
