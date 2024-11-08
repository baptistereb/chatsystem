package org.messanger.models;
import java.io.IOException;
import java.net.*;

public class NetworkReceiver extends Thread {
    private int listeningPort;

    public NetworkReceiver(int port) {
        this.listeningPort = port;
        this.setName("NetworkReceiver");
    }

    @Override
    public void run() {
        DatagramSocket socket = null;
        try {
            socket = new DatagramSocket(12345);
        } catch (SocketException e) {
            throw new RuntimeException(e);
        }
        boolean running = true;
        byte[] buf = new byte[256];
        System.out.println("Listening on port "+this.listeningPort+"...");

        while (running) {
            DatagramPacket inPacket  = new DatagramPacket(buf, buf.length);
            try {
                socket.receive(inPacket);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            String received = new String(inPacket.getData(), 0, inPacket.getLength());

            System.out.println("["+this.getName()+"] ["+inPacket.getAddress()+":"+inPacket.getPort()+"] -> [/127.0.0.1:"+this.listeningPort+"]" + received);
        }
        socket.close();
        System.out.println("end listening");
    }
}