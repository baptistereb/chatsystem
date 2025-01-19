package fr.metavieprivee.messanger.tcpConnections;

import fr.metavieprivee.messanger.model.MessageManager;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class TCPTest {
    private static TCPReceiver receiver;
    private static ArrayList<String> testMessages = new ArrayList<>();

    @BeforeAll
    static void setupTCPReceiver() {
        receiver = new TCPReceiver(4242);
        receiver.start();
        receiver.addObserver((message, sender_uuid) -> testMessages.add(message));
    }

    @BeforeEach
    void clearMessages() {
        testMessages.clear();
    }

    @org.junit.jupiter.api.Test
    void sendNormalTCPPacket() {
        assertDoesNotThrow(() -> TCPSender.sendMessage("127.0.0.1", 4242, "Hello World"));
    }

    @org.junit.jupiter.api.Test
    void sendAnormalTCPPacket() {
        assertThrows(TCPErrorException.class, () -> {
            TCPSender.sendMessage("127.0.0.1", 25565, "Connaissez-vous l'IGS ?");
        });
    }

    @org.junit.jupiter.api.Test
    void receiveNormalTCPPacket() {
        assertDoesNotThrow(() -> TCPSender.sendMessage("127.0.0.1", 4242, "Hello World 2"));
        assertDoesNotThrow(() -> TCPSender.sendMessage("127.0.0.1", 4242, "Hello World 3"));
        assertDoesNotThrow(() -> TCPSender.sendMessage("127.0.0.1", 4242, "Hello World 4"));
        //wait for the messages to be received
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        assertEquals("Hello World 2", testMessages.get(0));
        assertEquals("Hello World 3", testMessages.get(1));
        assertEquals("Hello World 4", testMessages.get(2));
    }
}
