package fr.metavieprivee.messanger.controller;

import fr.metavieprivee.messanger.model.ContactManager;
import fr.metavieprivee.messanger.model.MessageManager;
import fr.metavieprivee.messanger.model.User;
import fr.metavieprivee.messanger.tcpConnections.TCPErrorException;
import fr.metavieprivee.messanger.tcpConnections.TCPSender;

public class ChatController {
    public static void sendMessage(String message, User user) {
        try {
            TCPSender.sendMessage(user.getIP(), user.getPort(), message);
            MessageManager.addMessage(message, ContactManager.getInstance().getMyUser(), user);
        } catch (TCPErrorException e) {
            throw new RuntimeException(e);
        }
    }

}
