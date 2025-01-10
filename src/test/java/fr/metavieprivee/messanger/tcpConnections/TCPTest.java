package fr.metavieprivee.messanger.tcpConnections;

import fr.metavieprivee.messanger.model.MessageManager;
import org.junit.jupiter.api.BeforeAll;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TCPTest {
    private static TCPReceiver receiver;

    @BeforeAll
    static void setupTCPReceiver() {
        receiver = new TCPReceiver(4242);
        receiver.start();

        receiver.addObserver((received) -> /* ajouter un message */);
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

    /*@org.junit.jupiter.api.Test
    void receiveNormalTCPPacket() {
        assertDoesNotThrow(() -> TCPSender.sendMessage("127.0.0.1", 4242, "Hello World 2"));
    }*/
}
