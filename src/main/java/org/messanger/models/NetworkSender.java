package org.messanger.models;

import java.net.*;

public class NetworkSender {
    private static byte[] buf = new byte[1024];
    private int listeningPort;

    public NetworkSender(int port) {
        this.listeningPort = port;
    }

    private static void setMsg(String msg) {
        buf = msg.getBytes();
    }

    public void sendMessage(String message, User recipient) throws Exception {
        DatagramSocket socket = new DatagramSocket(12346);

        if(message.length() <= 1024) {
            setMsg(message);
        } else {
            throw new Exception("Message too long");
        }

        DatagramPacket inPacket  = new DatagramPacket(buf, buf.length);
        InetAddress senderAddress = InetAddress.getByName(recipient.getIP());
        DatagramPacket outPacket = new DatagramPacket(buf, buf.length, senderAddress, recipient.getPort());
        socket.send(outPacket);

        System.out.println("[NetworkSender] [/127.0.0.1:"+this.listeningPort+"] -> ["+senderAddress+":"+recipient.getPort()+"]" + message);

        socket.close();

        System.out.println("end");
    }
}