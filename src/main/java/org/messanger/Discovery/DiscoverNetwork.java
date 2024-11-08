package org.messanger.Discovery;
import org.messanger.data.User;

import java.util.UUID;

public class DiscoverNetwork extends Thread {
    public DiscoverNetwork() throws Exception {
        User me = new User("pseudo", UUID.randomUUID().toString(), "127.0.0.1", 34567);
        UDPReceiver Receiver = new UDPReceiver(31337);
        Receiver.start();

        UDPSender test = new UDPSender(31338);

        User le = new User("Leandro", UUID.randomUUID().toString(), "192.168.40.127", 12345);

        test.sendMessage("yo le L",le);
    }
}