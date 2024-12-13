package fr.metavieprivee.messanger.model;

import static org.junit.jupiter.api.Assertions.*;

class ContactManagerTest {

    @org.junit.jupiter.api.Test
    void addContact() {
        ContactManager contactManager = new ContactManager();
        User user = new User("username", "uuid", "ip", 1234);
        contactManager.addContact(user);
        try {
            assertTrue(contactManager.isUserKnown(user));
        } catch (AlreadyTakenUsernameException e) {
            e.printStackTrace();
            fail();
        }
    }

    @org.junit.jupiter.api.Test
    void removeContact()  {
        ContactManager contactManager = new ContactManager();
        User user = new User("username", "uuid", "ip", 1234);
        contactManager.addContact(user);
        contactManager.removeContact(user.getID());
        try {
            assertFalse(contactManager.isUserKnown(user));
        } catch (AlreadyTakenUsernameException e) {
            e.printStackTrace();
            fail();
        }
    }

    @org.junit.jupiter.api.Test
    void getContactList() {
        ContactManager contactManager = new ContactManager();
        User user = new User("username", "uuid", "ip", 1234);
        User user2 = new User("username2", "uuid2", "ip2", 1235);
        User user3 = new User("username3", "uuid3", "ip3", 1236);
        contactManager.addContact(user);
        contactManager.addContact(user2);
        contactManager.addContact(user3);
        assertEquals(3, contactManager.getContactList().size());
    }

    @org.junit.jupiter.api.Test
    void isUserKnown() {
        ContactManager contactManager = new ContactManager();
        User user = new User("username", "uuid", "ip", 1234);
        contactManager.addContact(user);
        try {
            assertTrue(contactManager.isUserKnown(user));
        } catch (AlreadyTakenUsernameException e) {
            e.printStackTrace();
            fail();
        }
    }

    @org.junit.jupiter.api.Test
    void isUserKnownErrorUsernamealreadytaken() {
        ContactManager contactManager = new ContactManager();
        User user = new User("username", "uuid", "ip", 1234);
        User user2 = new User("username", "uuid2", "ip", 1234);
        contactManager.addContact(user);
        try {
            contactManager.isUserKnown(user2);
            fail();
        } catch (AlreadyTakenUsernameException e) {
            assertEquals("Username already taken", e.getMessage());
        }
    }

    @org.junit.jupiter.api.Test
    void isUserKnownchangepseudo() {
        ContactManager contactManager = new ContactManager();
        User user = new User("username", "uuid", "ip", 1234);
        User user2 = new User("username2", "uuid", "ip", 1234);
        contactManager.addContact(user);
        try {
            contactManager.isUserKnown(user2);
            assertTrue(contactManager.isUserKnown(user2));
            assertEquals("username2", contactManager.getUserContact(user.getID()).getUsername());
        } catch (AlreadyTakenUsernameException e) {
            fail();
        }
    }

    @org.junit.jupiter.api.Test
    void isUserKnownUpdateIpPort() {
        ContactManager contactManager = new ContactManager();
        User user = new User("username", "uuid", "ip", 1234);
        User user2 = new User("username", "uuid", "ip2", 1235);
        contactManager.addContact(user);
        try {
            contactManager.isUserKnown(user2);
            assertTrue(contactManager.isUserKnown(user2));
            assertEquals("ip2", contactManager.getUserContact(user.getID()).getIP());
            assertEquals(1235, contactManager.getUserContact(user.getID()).getPort());
        } catch (AlreadyTakenUsernameException e) {
            fail();
        }
    }

    @org.junit.jupiter.api.Test
    void isUserKnowNewSessionSameIpPort() {
        ContactManager contactManager = new ContactManager();
        User user = new User("username", "uuid", "ip", 1234);
        User user2 = new User("username2", "uuid2", "ip", 1234);
        contactManager.addContact(user);
        try {
            contactManager.isUserKnown(user2);
            assertTrue(contactManager.isUserKnown(user2));
            assertEquals("uuid2", contactManager.getUserContact(user.getID()).getID());
            assertEquals("username2", contactManager.getUserContact(user.getID()).getUsername());
        } catch (AlreadyTakenUsernameException e) {
            fail();
        }
    }


    @org.junit.jupiter.api.Test
    void getUserContact() {
        ContactManager contactManager = new ContactManager();
        User user = new User("username", "uuid", "ip", 1234);
        contactManager.addContact(user);
        assertEquals(user, contactManager.getUserContact(user.getID()));
    }

    @org.junit.jupiter.api.Test
    void updateUsername() {
        ContactManager contactManager = new ContactManager();
        User user = new User("username", "uuid", "ip", 1234);
        contactManager.addContact(user);
        contactManager.updateUsername(user.getID(), "newUsername");
        assertEquals("newUsername", contactManager.getUserContact(user.getID()).getUsername());
    }

    @org.junit.jupiter.api.Test
    void updateIPPort() {
        ContactManager contactManager = new ContactManager();
        User user = new User("username", "uuid", "ip", 1234);
        contactManager.addContact(user);
        contactManager.updateIPPort(user.getID(), "newIp", 4321);
        assertEquals("newIp", contactManager.getUserContact(user.getID()).getIP());
        assertEquals(4321, contactManager.getUserContact(user.getID()).getPort());
    }


}