package fr.metavieprivee.messanger.controller;

import fr.metavieprivee.messanger.model.ContactManager;
import fr.metavieprivee.messanger.model.MessageManager;
import fr.metavieprivee.messanger.model.PlaySound;
import fr.metavieprivee.messanger.model.User;
import fr.metavieprivee.messanger.tcpConnections.TCPErrorException;
import fr.metavieprivee.messanger.tcpConnections.TCPSender;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ChatController {

    private static final Logger LOGGER = LogManager.getLogger(ChatController.class);

    public static void sendMessage(String message, User user) throws TCPErrorException {
        try {
            TCPSender.sendMessage(user.getIP(), user.getPort(), message);
            MessageManager.addMessage(message, ContactManager.getInstance().getMyUser(), user);
        } catch (TCPErrorException e) {
            LOGGER.error("[TCP] Erreur lors de l'envoi du message");
            throw new TCPErrorException("Erreur durant l'envoi du message");
        }
    }

    public static void playNotificationSound(User user) {
        if (!user.isMute() && !user.equals(ContactManager.getInstance().getMyUser())) {
            LOGGER.debug("Playing notification sound");
            PlaySound playSound = new PlaySound();
            playSound.playNotificationSound(); // Jouer un son sauf si l'utilisateur est "muté"
        } else {
            LOGGER.debug("Don't play notification sound -> user mute");
        }
    }
}
