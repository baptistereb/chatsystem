package fr.metavieprivee.messanger.tcpConnections;
import java.io.PrintWriter;
import java.net.Socket;

import fr.metavieprivee.messanger.Discovery.DiscoverNetworkController;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TCPSender {
    private static final Logger LOGGER = LogManager.getLogger(ModuleLayer.Controller.class);

    public static void sendMessage(String serverHost, int serverPort, String message) throws TCPErrorException {
        LOGGER.info("[TCP] Envoi du message synchrone");
        try (Socket socket = new Socket(serverHost, serverPort);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
            LOGGER.info("[TCP] Envoie à " + serverHost + ":" + serverPort + " de : " + message);
            String my_uuid = DiscoverNetworkController.getMy_UUID();
            out.println(my_uuid + "::" + message);
        } catch (Exception e) {
            LOGGER.error("[TCP] Erreur lors de l'envoi du message", e);
            throw new TCPErrorException("Error Sending [" + message + "] to " + serverHost + ":" + serverPort);
        }
    }
}