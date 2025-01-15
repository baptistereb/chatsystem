package fr.metavieprivee.messanger.model;

import org.junit.jupiter.api.BeforeEach;


import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class ConversationTest {

    private User user1;
    private User user2;
    private Message message1;
    private Message message2;
    private Conversation conversation;

    @BeforeEach
    void setUp() {
        user1 = new User("Alice", "uuid1", "ip1", 1234);
        user2 = new User("Bob", "uuid2", "ip2", 1235);
        conversation = new Conversation(user1, user2);

        message1 = new Message(user1, user2, "Hello Bob!");
        message2 = new Message(user2, user1, "Hi Alice!");
    }

    @org.junit.jupiter.api.Test
    void testGetRemoteUser() {
        assertEquals(user2, conversation.getRemoteUser());
    }

    @org.junit.jupiter.api.Test
    void testGetMe() {
        assertEquals(user1, conversation.getMe());
    }

    @org.junit.jupiter.api.Test
    void testGetMessagesInitiallyEmpty() {
        ArrayList<Message> messages = conversation.getMessages();
        assertTrue(messages.isEmpty());
    }

    @org.junit.jupiter.api.Test
    void testAddMessage() {
        conversation.addMessage(message1);
        assertEquals(1, conversation.getMessages().size());
        assertEquals(message1, conversation.getMessages().get(0));
    }

    @org.junit.jupiter.api.Test
    void testAddMultipleMessages() {
        conversation.addMessage(message1);
        conversation.addMessage(message2);
        assertEquals(2, conversation.getMessages().size());
        assertEquals(message1, conversation.getMessages().get(0));
        assertEquals(message2, conversation.getMessages().get(1));
    }

    @org.junit.jupiter.api.Test
    void testToString() {
        conversation.addMessage(message1);
        conversation.addMessage(message2);

        String expectedOutput = "-----------------------------------------------------------\n" +
                "Conversation between Alice and Bob\n" +
                "-----------------------------------------------------------\n" +
                "Sender  |   Recipient   |   Content\n" +
                "-----------------------------------------------------------\n" +
                "Alice | Bob | Hello Bob!\n" +
                "Bob | Alice | Hi Alice!\n" +
                "-----------------------------------------------------------\n";

        assertEquals(expectedOutput, conversation.toString());
    }
}
