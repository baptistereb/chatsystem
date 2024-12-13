package fr.metavieprivee.messanger.Discovery;

import java.net.*;

public class UDPSender {
    private static byte[] buf = new byte[1024];
    private static int port;

    public UDPSender(int port) {
        this.port = port;
    }

    private static void setMsg(String msg) {
        buf = msg.getBytes();
    }

    public void sendMessage(String message, String IPaddress) throws Exception {
        DatagramSocket socket = new DatagramSocket();

        if(message.length() <= 256) {
            setMsg(message);
        } else {
            throw new Exception("Message too long");
        }

        InetAddress senderAddress = InetAddress.getByName(IPaddress);
        DatagramPacket outPacket = new DatagramPacket(buf, buf.length, senderAddress, this.port);
        socket.send(outPacket);

        socket.close();
    }

    public void broadcastMessage(String message) throws Exception {
        this.sendMessage(message, "255.255.255.255");
    }
}