package org.messanger.Discovery;

import org.messanger.data.ContactManager;
import java.io.IOException;
import java.net.*;
import java.util.ArrayList;
import java.util.List;

public class UDPReceiver extends Thread {
    private final List<Observer> observers = new ArrayList<>();

    private int listeningPort;

    public UDPReceiver(int port) {
        this.listeningPort = port;
        this.setName("NetworkReceiver");
    }

    public interface Observer {
        void handle(String received, InetAddress origin);
    }

    public void addObserver(Observer obs) {
        synchronized (this.observers) {
            this.observers.add(obs);
        }
    }

    @Override
    public void run() {
        DatagramSocket socket = null;
        try {
            socket = new DatagramSocket(this.listeningPort);
        } catch (SocketException e) {
            throw new RuntimeException(e);
        }
        boolean running = true;
        byte[] buf = new byte[256];

        while (running) {
            DatagramPacket inPacket  = new DatagramPacket(buf, buf.length);
            try {
                socket.receive(inPacket);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            String received = new String(inPacket.getData(), 0, inPacket.getLength());
            synchronized (this.observers) {
                for (Observer obs : this.observers) {
                    obs.handle(received, inPacket.getAddress());
                }
            }
        }
        socket.close();
    }
}