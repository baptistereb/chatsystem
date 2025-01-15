package fr.metavieprivee.messanger.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

    private User sender;
    private User recipient;
    private String content;
    private Message message;

    @BeforeEach
    void setUp() {
        sender = new User("Pierre", "uuid1", "ip1", 1234);
        recipient = new User("Sylvain", "uuid2", "ip2", 1235);
        content = "Rend l'argent!";
        message = new Message(sender, recipient, content);
    }

    @org.junit.jupiter.api.Test
    void testGetSender() {
        assertEquals(sender, message.getSender());
    }

    @org.junit.jupiter.api.Test
    void testGetRecipient() {
        assertEquals(recipient, message.getRecipient());
    }

    @org.junit.jupiter.api.Test
    void testGetContent() {
        assertEquals(content, message.getContent());
    }

    @org.junit.jupiter.api.Test
    void testGetTime() {
        Date now = new Date();
        assertTrue(message.getTime().getTime() <= now.getTime());
        assertTrue(message.getTime().getTime() > now.getTime() - 1000); // Message was created within the last second
    }
}
