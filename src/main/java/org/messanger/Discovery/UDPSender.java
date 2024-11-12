package org.messanger.Discovery;

import org.messanger.data.User;

import java.net.*;

public class UDPSender {
    private static byte[] buf = new byte[1024];
    private int sendingPort;

    public UDPSender(int port) {
        this.sendingPort = port;
    }

    private static void setMsg(String msg) {
        buf = msg.getBytes();
    }

    public void sendMessage(String message, String IPaddress, int port) throws Exception {
        DatagramSocket socket = new DatagramSocket(sendingPort);

        if(message.length() <= 256) {
            setMsg(message);
        } else {
            throw new Exception("Message too long");
        }

        DatagramPacket inPacket  = new DatagramPacket(buf, buf.length);
        InetAddress senderAddress = InetAddress.getByName(IPaddress);
        DatagramPacket outPacket = new DatagramPacket(buf, buf.length, senderAddress, port);
        socket.send(outPacket);

        //System.out.println("[NetworkSender] [/127.0.0.1:"+this.sendingPort+"] -> ["+IPaddress+":"+port+"] : " + message);

        socket.close();
    }

    public void broadcastMessage(String message, int port) throws Exception {
        this.sendMessage(message, "255.255.255.255", port);
    }
}