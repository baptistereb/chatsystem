package fr.metavieprivee.messanger.model;

import fr.metavieprivee.messanger.Discovery.DiscoverNetworkController;
import org.junit.jupiter.api.BeforeEach;
import java.util.ArrayList;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

class MessageManagerTest {

    private MessageManager messageManager;
    private User myUser;
    private User remoteUser;

    @BeforeEach
    void setUp() {
        // Initialiser les utilisateurs
        myUser = new User("Sylvain", DiscoverNetworkController.getMy_UUID(), "127.0.0.1", 1234);
        remoteUser = new User("Pierre", UUID.randomUUID().toString(), "127.0.0.1", 1235);
        ContactManager.getInstance().addContact(myUser);
        ContactManager.getInstance().addContact(remoteUser);
        messageManager = MessageManager.getInstance();
    }

    @org.junit.jupiter.api.Test
    void testSetup() {
        assertNotNull(ContactManager.getInstance().getMyUser(), "[TEST-ERROR] MyUser should be initialized in ContactManager.");
        assertNotNull(ContactManager.getInstance().getUserContact(remoteUser.getID()), "[TEST-ERROR] RemoteUser should be added to ContactManager.");
    }

    @org.junit.jupiter.api.Test
    void testAddMessage() {
        assertNotNull(ContactManager.getInstance().getMyUser(), "[TEST-ERROR] MyUser should be initialized.");
        assertNotNull(ContactManager.getInstance().getUserContact(remoteUser.getID()), "[TEST-ERROR] RemoteUser should exist in ContactManager.");
        MessageManager.addMessage("Pas toi... Tu sais ce que je sais...", myUser, remoteUser);
        ArrayList<Message> messages = messageManager.getMessages(remoteUser);
        assertEquals(1, messages.size(), "[TEST-ERROR] Message count should be 1.");
        assertEquals("Pas toi... Tu sais ce que je sais...", messages.get(0).getContent());
    }

    @org.junit.jupiter.api.Test
    void testAddMessageFromTCP() {
        assertNotNull(ContactManager.getInstance().getUserContact(remoteUser.getID()), "[TEST-ERROR] RemoteUser should exist in ContactManager.");
        MessageManager.addMessageFromTCP("Je suis le compte de menthe et cristaux", remoteUser.getID());
        ArrayList<Message> messages = messageManager.getMessages(remoteUser);
        assertEquals(1, messages.size(), "[TEST-ERROR] Message count should be 1 after TCP addition.");
        assertEquals("Je suis le compte de menthe et cristaux", messages.get(0).getContent());
    }
}