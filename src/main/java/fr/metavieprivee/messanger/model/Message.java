package fr.metavieprivee.messanger.model;

import java.util.Date;

public class Message {
    private final User sender;
    private final User recipient;
    private final Date time; // not implemented yet
    private final String content;

    public Message(User sender, User recipient, String content) {
        this.sender = sender;
        this.recipient = recipient;
        this.time = new Date();
        this.content = content;
    }

    public User getSender() {
        return sender;
    }

    public User getRecipient() {
        return recipient;
    }

    public Date getTime() {
        return time;
    }

    public String getContent() {
        return content;
    }
}
