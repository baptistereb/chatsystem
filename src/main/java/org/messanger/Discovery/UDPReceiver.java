package org.messanger.Discovery;
import org.messanger.data.ContactManager;
import org.messanger.data.User;

import java.io.IOException;
import java.net.*;
import java.util.UUID;

public class UDPReceiver extends Thread {
    private int listeningPort;
    private ContactManager contactList ;

    public UDPReceiver(int port, ContactManager CL) {
        this.listeningPort = port;
        this.setName("NetworkReceiver");
        this.contactList= CL;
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
        System.out.println("Listening on port "+this.listeningPort+"...");

        while (running) {
            DatagramPacket inPacket  = new DatagramPacket(buf, buf.length);
            try {
                socket.receive(inPacket);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            String received = new String(inPacket.getData(), 0, inPacket.getLength());

            System.out.println("["+this.getName()+"] ["+inPacket.getAddress()+":"+inPacket.getPort()+"] -> [/127.0.0.1:"+this.listeningPort+"] : " + received);
            parseMessage(received, inPacket.getAddress().toString());
        }
        socket.close();
        System.out.println("end listening");
    }

    public void parseMessage(String message, String IP) {
        String[] parts = message.split(" ");
        if (parts[0].equalsIgnoreCase("SCREAM_WHO_AM_I")) {
            if (parts.length == 4) {
                try {
                    int port = Integer.parseInt(parts[1]);
                    UUID uuid = UUID.fromString(parts[2]);
                    String pseudo = parts[3];
                    if (!pseudo.isEmpty()) {
                        User user = new User(pseudo, uuid.toString(),IP, port);
                        contactList.addUniqueContact(user);
                    } else {
                        System.out.println("Reject : Invalid pseudo.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Reject : Port is not a valid integer.");
                } catch (IllegalArgumentException e) {
                    System.out.println("Reject : UUID is not valid.");
                }
            } else {
                System.out.println("Reject : Incorrect number of parameters in message.");
            }
        } else {
            System.out.println("Reject : Message type is not SCREAM_WHO_AM_I.");
        }
    }
}