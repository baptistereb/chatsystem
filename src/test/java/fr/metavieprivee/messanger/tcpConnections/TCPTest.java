package fr.metavieprivee.messanger.tcpConnections;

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
        receiver.addObserver((message, sender) -> {
            if (message.startsWith("TCP ")) {
                testMessages.add(message);
            }
        });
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
        assertDoesNotThrow(() -> TCPSender.sendMessage("127.0.0.1", 4242, "TCP Hello World 2"));
        assertDoesNotThrow(() -> TCPSender.sendMessage("127.0.0.1", 4242, "TCP Hello World 3"));
        assertDoesNotThrow(() -> TCPSender.sendMessage("127.0.0.1", 4242, "TCP Hello World 4"));
        //wait for the messages to be received
        long timeout = System.currentTimeMillis() + 3000;
        while (testMessages.size() < 3 && System.currentTimeMillis() < timeout) {
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        assertTrue(testMessages.contains("TCP Hello World 2"));
        assertTrue(testMessages.contains("TCP Hello World 3"));
        assertTrue(testMessages.contains("TCP Hello World 4"));
    }
}
