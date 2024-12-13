package fr.metavieprivee.messanger.model;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @org.junit.jupiter.api.Test
    void getUsername() {
        User user = new User("username", "uuid", "ip", 1234);
        assertEquals("username", user.getUsername());
    }

    @org.junit.jupiter.api.Test
    void getID() {
        User user = new User("username", "uuid", "ip", 1234);
        assertEquals("uuid", user.getID());
    }

    @org.junit.jupiter.api.Test
    void getIP() {
        User user = new User("username", "uuid", "ip", 1234);
        assertEquals("ip", user.getIP());
    }

    @org.junit.jupiter.api.Test
    void getPort() {
        User user = new User("username", "uuid", "ip", 1234);
        assertEquals(1234, user.getPort());
    }

    @org.junit.jupiter.api.Test
    void setUsername() {
        User user = new User("username", "uuid", "ip", 1234);
        user.setUsername("newUsername");
        assertEquals("newUsername", user.getUsername());
    }

    @org.junit.jupiter.api.Test
    void testToString() {
        User user = new User("username", "uuid", "ip", 1234);
        assertEquals("uuid, username, 1234, ip", user.toString());
    }

    @org.junit.jupiter.api.Test
    void equals() {
        User user1 = new User("username", "uuid", "ip", 1234);
        User user2 = new User("username", "uuid", "ip", 1234);
        assertEquals(user1, user2);
    }

    @org.junit.jupiter.api.Test
    void setIp() {
        User user = new User("username", "uuid", "ip", 1234);
        user.setIp("newIp");
        assertEquals("newIp", user.getIP());
    }

    @org.junit.jupiter.api.Test
    void setPort() {
        User user = new User("username", "uuid", "ip", 1234);
        user.setPort(4321);
        assertEquals(4321, user.getPort());
    }

    @org.junit.jupiter.api.Test
    void setUuid() {
        User user = new User("username", "uuid", "ip", 1234);
        user.setUuid("newUuid");
        assertEquals("newUuid", user.getID());
    }

}