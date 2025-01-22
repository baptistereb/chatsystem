package fr.metavieprivee.messanger.Discovery;

import org.junit.jupiter.api.BeforeAll;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class UDPTest {
    private static UDPReceiver receiver;
    private static UDPSender emitter;
    private static ArrayList<String> testMessages = new ArrayList<>();

    @BeforeAll
    static void setupUDPReceiver() {
        receiver = new UDPReceiver(4242);
        emitter = new UDPSender(4242);
        receiver.start();
        receiver.addObserver((message, inet_address) -> testMessages.add(message));
    }

    @org.junit.jupiter.api.Test
    void sendNormalUDPPacket() {
        assertDoesNotThrow(() -> emitter.sendMessage("Hello world", "127.0.0.1"));
    }

    @org.junit.jupiter.api.Test
    void sendBadUDPPacket() {
        assertThrows(Throwable.class, () -> {
            UDPSender emitter2 = new UDPSender(132000);
            emitter2.sendMessage("Le prix du 1000tiplat", "127.0.0.1");
        });
    }

    @org.junit.jupiter.api.Test
    void receiveNormalUDPPacket() {
        assertDoesNotThrow(() -> emitter.sendMessage("Hello World 2", "127.0.0.1"));
        assertDoesNotThrow(() -> emitter.sendMessage("Hello World 2", "127.0.0.1"));
        assertDoesNotThrow(() -> emitter.sendMessage("Hello World 3", "127.0.0.1"));
        assertDoesNotThrow(() -> emitter.sendMessage("Hello World 3", "127.0.0.1"));
        assertDoesNotThrow(() -> emitter.sendMessage("Hello World 4", "127.0.0.1"));
        assertDoesNotThrow(() -> emitter.sendMessage("Hello World 4", "127.0.0.1"));
        //wait for the messages to be received
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        assertFalse(testMessages.isEmpty());
        assertTrue(testMessages.contains("Hello World 2"));
        assertTrue(testMessages.contains("Hello World 3"));
        assertTrue(testMessages.contains("Hello World 4"));
    }
}
