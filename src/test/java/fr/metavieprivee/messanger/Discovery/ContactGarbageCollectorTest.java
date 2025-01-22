package fr.metavieprivee.messanger.Discovery;

import fr.metavieprivee.messanger.model.AlreadyTakenUsernameException;
import fr.metavieprivee.messanger.model.ContactManager;
import fr.metavieprivee.messanger.model.User;
import org.junit.jupiter.api.BeforeAll;

import static org.junit.jupiter.api.Assertions.*;

public class ContactGarbageCollectorTest {
    private static final ContactGarbageCollector contactGarbageCollector = new ContactGarbageCollector(31339, "me", 50);
    private static final User me = new User("ItsMeMario", "me", "127.0.0.1", 3141);
    private static final User pierre = new User("pierrot", "comte-de-menthe-et-cristaux", "127.0.0.1", 5926);
    private static final ContactManager contactList = ContactManager.getInstance();

    @BeforeAll
    static void setupContactGarbageCollector() {
        contactList.addContact(me);
        contactList.addContact(pierre);

        // en lançant ça, on est certains que l'utilisateur "me" ne se déconnectera pas car il envoie et reçois des still alive
        UDPReceiver receiver = new UDPReceiver(31339);
        receiver.addObserver((received, origin) -> {
            String[] parts = received.split(" ");

            if(parts[0].equalsIgnoreCase("STILL_ALIVE")) {
                try {
                    String receiverUid = parts[1];
                    if (contactList.getUserContact(receiverUid) != null) {
                        contactList.updateTTL(receiverUid);
                    }
                } catch (Exception e) {
                    fail();
                }
            }
        });
        receiver.start();

        contactGarbageCollector.start();
    }

    @org.junit.jupiter.api.Test
    void DisconnectedUsers() {
        try {
            assertTrue(contactList.isUserKnown(me));
            assertTrue(contactList.isUserKnown(pierre));
        } catch (AlreadyTakenUsernameException e) {
            fail();
        }

        try {
            Thread.sleep(250); // temps de 5 ttl (ici fixé à 50ms mais normalement 1 seconde (donc 5 sec avant de se faire deco)
        } catch (InterruptedException e) {
            fail();
        }

        // ici le TTL de pierre a normalement expiré mais celui de "me" a été update par ContactGarbageCollector
        try {
            assertTrue(contactList.isUserKnown(me));
            assertFalse(contactList.isUserKnown(pierre));
        } catch (AlreadyTakenUsernameException e) {
            fail();
        }
    }
}
