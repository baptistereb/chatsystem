package fr.metavieprivee.messanger.tcpConnections;
import java.io.PrintWriter;
import java.net.Socket;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TCPSender {
    private static final Logger LOGGER = LogManager.getLogger(ModuleLayer.Controller.class);

    public static void sendMessage(String serverHost, int serverPort, String message) {
        LOGGER.info("[TCP] Creation de Thread d'émission");
        new Thread(() -> {
            try (Socket socket = new Socket(serverHost, serverPort);
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                LOGGER.info("[TCP] Envoie à " + serverHost + ":" + serverPort + " de : " + message);
                out.println(message);
            } catch (Exception e) {
                LOGGER.error("[TCP] Erreur lors de l'envoi du message", e);
            }
        }).start();
    }
}