package fr.metavieprivee.messanger.controller;

import fr.metavieprivee.messanger.model.User;
import fr.metavieprivee.messanger.tcpConnections.TCPErrorException;
import fr.metavieprivee.messanger.tcpConnections.TCPReceiver;
import org.junit.jupiter.api.BeforeAll;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ChatControllerTest {

    @BeforeAll
    static void setupTCPReceiver() {
        TCPReceiver receiver = new TCPReceiver(4244);
        receiver.start();
        receiver.addObserver((message, sender_uuid) -> {
        });
    }

    @org.junit.jupiter.api.Test
    void sendMessage() {
        assertDoesNotThrow(() -> ChatController.sendMessage("message", new User("username", UUID.randomUUID().toString(), "127.0.0.1", 4244)));
    }

    @org.junit.jupiter.api.Test
    void sendMessageThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> ChatController.sendMessage("message", null));
    }

    @org.junit.jupiter.api.Test
    void sendMessageThrowsTCPErrorException() {
        assertThrows(TCPErrorException.class, () -> ChatController.sendMessage("message", new User("username", UUID.randomUUID().toString(), "127.0.0.1", 25565)));

    }
}