package org.messanger.Discovery;
import org.messanger.data.ContactManager;
import org.messanger.data.User;
import java.io.IOException;
import java.net.*;
import java.util.UUID;

public class UDPReceiver extends Thread {
    private int listeningPort;
    private int clavardageReception;
    private ContactManager contactList ;
    private UDPSender sender;
    private DiscoverNetwork discovernetwork;
    private boolean messageReceived = false; // Indicateur pour vérifier si un message a été reçu


    public UDPReceiver(int port, int port_clavardage_reception, ContactManager CL, UDPSender Sender, DiscoverNetwork dn) {
        this.listeningPort = port;
        this.clavardageReception = port_clavardage_reception;
        this.setName("NetworkReceiver");
        this.contactList= CL;
        this.sender = Sender;
        this.discovernetwork = dn;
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
        //System.out.println("Listening on port "+this.listeningPort+"...");

        while (running) {
            DatagramPacket inPacket  = new DatagramPacket(buf, buf.length);
            try {
                socket.receive(inPacket);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            String received = new String(inPacket.getData(), 0, inPacket.getLength());


            //System.out.println("["+this.getName()+"] ["+inPacket.getAddress()+":"+inPacket.getPort()+"] -> [/127.0.0.1:"+this.listeningPort+"] : " + received);
            parseMessage(received, inPacket.getAddress().toString());
        }
        socket.close();
        //System.out.println("end listening");
    }

    public void parseMessage(String message, String IP) {
        String[] parts = message.split(" ");

        if(IP.charAt(0)=='/') {
            IP = IP.substring(1);
        }

        if (parts[0].equalsIgnoreCase("SCREAM_WHO_AM_I")) {
            if (parts.length == 4) {
                try {
                    int port = Integer.parseInt(parts[1]);
                    UUID uuid = UUID.fromString(parts[2]);
                    String pseudo = parts[3];
                    if (!pseudo.isEmpty()) {
                        User user = new User(pseudo, uuid.toString(),IP, listeningPort);
                        try {
                            contactList.addUniqueContact(user);
                        } catch (Exception e) {
                            //System.err.println("Oh no " + e);
                           try {
                               sender.sendMessage("WAIT_A_MINUTE_WHO_ARE_YOU", IP, listeningPort);
                            } catch (Exception e1) {
                                System.out.println("Reject : User already known but impossible to send message.");
                            }
                        }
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
        } else if(parts[0].equalsIgnoreCase("WAIT_A_MINUTE_WHO_ARE_YOU")) {

            // Mettre à jour l'indicateur si un message est reçu
            messageReceived = true;

            System.out.println("Reject : User already known.");
            try {
                discovernetwork.askPseudo();
            }
            catch (Exception e) {
                System.err.println(e);
                System.exit(1);
            }
        } else if(parts[0].equalsIgnoreCase("KNOCK_KNOCK")) {
            try {
                sender.sendMessage("SCREAM_WHO_AM_I "+this.clavardageReception+" "+this.discovernetwork.getUUID()+" "+this.discovernetwork.getMyPseudo(), IP, this.listeningPort);
            } catch (Exception e) {
                System.err.println(e);
                System.exit(1);
            }
        }  else if(parts[0].equalsIgnoreCase("STILL_ALIVE")) {
            try {
                String recieverUid = parts[1];
                if (contactList.getUserContact(recieverUid)==null) {
                    sender.sendMessage("SCREAM_WHO_AM_I "+this.clavardageReception+" "+this.discovernetwork.getUUID()+" "+this.discovernetwork.getMyPseudo(), IP, this.listeningPort);
                }else{
                    this.contactList.updateTTL(recieverUid);
                }

            } catch (Exception e) {
                System.err.println(e);
                System.exit(1);
            }
        } else{
            System.out.println("Reject : Message not recognized");
        }
    }

    public ContactManager getContactList() {
        return contactList;
    }

    // Méthode pour savoir si un message a été reçu
    public boolean isMessageReceived() {
        return messageReceived;
    }

    // Réinitialiser l'indicateur après chaque vérification
    public void resetMessageReceived() {
        messageReceived = false;
    }
}