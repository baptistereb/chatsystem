package fr.metavieprivee.messanger.tcpConnections;
import java.io.PrintWriter;
import java.net.Socket;

import fr.metavieprivee.messanger.Discovery.DiscoverNetworkController;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TCPSender {
    private static final Logger LOGGER = LogManager.getLogger(TCPSender.class);

    public static void sendMessage(String serverHost, int serverPort, String message) throws TCPErrorException {
        LOGGER.info("[TCP] Envoi du message synchrone");
        try (Socket socket = new Socket(serverHost, serverPort);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

            String my_uuid = DiscoverNetworkController.getMy_UUID();
            String fullMessage = my_uuid + "::" + message;

            // Envoyer le message
            LOGGER.info("[TCP] Envoi à {}:{} de : {}", serverHost, serverPort, fullMessage);
            out.println(fullMessage);
        } catch (Exception e) {
            LOGGER.error("[TCP] Erreur lors de l'envoi du message");
            throw new TCPErrorException("Error Sending [" + message + "] to " + serverHost + ":" + serverPort);
        }
    }
}
