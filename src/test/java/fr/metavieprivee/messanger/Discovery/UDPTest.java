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
        receiver = new UDPReceiver(3643);
        emitter = new UDPSender(3643);
        receiver.start();
        receiver.addObserver((message, sender) -> {
            if (message.startsWith("UDP ")) {
                testMessages.add(message);
            }
        });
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
        assertDoesNotThrow(() -> emitter.sendMessage("UDP Hello World 2", "127.0.0.1"));
        assertDoesNotThrow(() -> emitter.sendMessage("UDP Hello World 3", "127.0.0.1"));
        assertDoesNotThrow(() -> emitter.sendMessage("UDP Hello World 4", "127.0.0.1"));
        //wait for the messages to be received
        long timeout = System.currentTimeMillis() + 3000;
        while (testMessages.isEmpty() && System.currentTimeMillis() < timeout) {
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        //en soit y'a pas de garanti d'acheminement avec UDP donc on regarde si l'un des 3 packets au moins est reçu (improbable que les 3 fails)
        assertTrue(testMessages.contains("UDP Hello World 2") || testMessages.contains("UDP Hello World 3") || testMessages.contains("UDP Hello World 4"));
    }

}