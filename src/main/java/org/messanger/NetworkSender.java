package org.messanger;
import java.io.IOException;
import java.net.*;

public class NetworkSender {
    private static byte[] buf = new byte[1024];
    private final int listeningPort = 12345;

    private static void setMsg(String msg) {
        buf = msg.getBytes();
    }

    public static void sendMessage(String message, User recipient) throws Exception {
        DatagramSocket socket = new DatagramSocket(12346);
        boolean running = true;

        if(message.length() <= 1024) {
            setMsg(message);
        } else {
            throw new Exception("Message too long");
        }

        while (running) {
            DatagramPacket inPacket  = new DatagramPacket(buf, buf.length);
            InetAddress senderAddress = InetAddress.getByName(recipient.getIP());
            DatagramPacket outPacket = new DatagramPacket(buf, buf.length, senderAddress, recipient.getPort());
            socket.send(outPacket);
        }
        socket.close();

        System.out.println("end");
    }
}