package org.messanger.Discovery;
import org.messanger.data.ContactManager;
import org.messanger.data.User;

import java.util.UUID;

public class DiscoverNetwork extends Thread {
    private final int port_discovery_emission = 31337;
    private final int port_discovery_reception = 31337;
    private final int port_clavardage_reception = 31415;
    private final String my_uid = UUID.randomUUID().toString();
    private String my_pseudo = "yo";

    public DiscoverNetwork() throws Exception {
        ContactManager contactList = new ContactManager();

        UDPReceiver Receiver = new UDPReceiver(port_discovery_reception, contactList);

        Receiver.start();

        UDPSender test = new UDPSender(31338);

        test.broadcastMessage("SCREAM_WHO_AM_I "+port_clavardage_reception+" "+my_uid+" "+my_pseudo, port_discovery_emission);
    }
}