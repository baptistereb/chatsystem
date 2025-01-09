package fr.metavieprivee.messanger.controller;

import fr.metavieprivee.messanger.model.User;
import fr.metavieprivee.messanger.tcpConnections.TCPErrorException;
import fr.metavieprivee.messanger.tcpConnections.TCPSender;

public class ChatController {
    public static void sendMessage(String message, User user) {
        try {
            TCPSender.sendMessage(user.getIP(), user.getPort(), message);
        } catch (TCPErrorException e) {
            throw new RuntimeException(e);
        }
    }

}
