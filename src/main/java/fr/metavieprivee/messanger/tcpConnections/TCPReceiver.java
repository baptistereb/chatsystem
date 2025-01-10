package fr.metavieprivee.messanger.tcpConnections;

import fr.metavieprivee.messanger.Discovery.UDPReceiver;
import fr.metavieprivee.messanger.model.MessageManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.*;
import java.net.*;
import java.util.ArrayList;
import java.util.List;

public class TCPReceiver extends Thread {
    private int port;
    private ServerSocket serverSocket;
    private static final Logger LOGGER = LogManager.getLogger(ModuleLayer.Controller.class);

    private final List<TCPReceiver.Observer> observers = new ArrayList<>();

    public interface Observer {
        void handle(String message);
    }

    public void addObserver(TCPReceiver.Observer obs) {
        synchronized (this.observers) {
            this.observers.add(obs);
        }
    }

    public TCPReceiver(int port) {
        this.port = port;
    }

    @Override
    public void run() {
        try {
            serverSocket = new ServerSocket(port);
            LOGGER.info("[TCP]  Receiver started on port: " + port);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                new Thread(() -> handleClient(clientSocket)).start();
            }
        } catch (IOException e) {
            LOGGER.error("[TCP] Error in Receiver: " + e.getMessage());
        }
    }

    private void handleClient(Socket clientSocket) {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {
            String message;
            while ((message = in.readLine()) != null) {
                LOGGER.info("Received: " + message);
                synchronized (this.observers) {
                    for (TCPReceiver.Observer obs : this.observers) {
                        obs.handle(message);
                    }
                }
            }
        } catch (IOException e) {
            LOGGER.error("[TCP] Error handling client: " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                LOGGER.error("[TCP] Error closing client socket: " + e.getMessage());
            }
        }
    }
}
