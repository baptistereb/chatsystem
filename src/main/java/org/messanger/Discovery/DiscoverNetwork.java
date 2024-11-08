package org.messanger.Discovery;
import org.messanger.data.ContactManager;
import org.messanger.data.User;

import java.util.UUID;

public class DiscoverNetwork extends Thread {
    private final int port_discovery = 31337;

    public DiscoverNetwork() throws Exception {
        User me = new User("pseudo", UUID.randomUUID().toString(), "127.0.0.1", 34567);
        ContactManager contactList = new ContactManager();
        UDPReceiver Receiver = new UDPReceiver(port_discovery,contactList);
        Receiver.start();

        UDPSender test = new UDPSender(31338);

        //test.sendMessage("SCREAM_WHO_AM_I 34567 "+me.getID().toString()+" "+me.getUsername(),"192.168.40.255", port_discovery);
    }
}