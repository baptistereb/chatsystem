package org.messanger;
import org.messanger.controllers.DiscoverNetwork;
import org.messanger.models.NetworkReceiver;
import org.messanger.models.NetworkSender;
import org.messanger.models.User;

import java.util.UUID;

public class Main {
    public static void main(String[] args) throws Exception {
        User me = new User("pseudo", UUID.randomUUID().toString(), "127.0.0.1", 34567);
        NetworkReceiver Receiver = new NetworkReceiver(me.getPort());
        Receiver.start();
        DiscoverNetwork discoverNetwork = new DiscoverNetwork(me, );

        /*NetworkSender test = new NetworkSender(12345);
        User le = new User("Leandro", UUID.randomUUID().toString(), "192.168.40.127", 12345);
        test.sendMessage("yo le L",le);
        */
    }
}