package fr.metavieprivee.messanger.controller;

import fr.metavieprivee.messanger.model.User;
import fr.metavieprivee.messanger.tcpConnections.TCPSender;

public class ChatController {
    public static void sendMessage(String message, User user) {
        TCPSender.sendMessage(user.getIP(), user.getPort(), message);
    }

}
