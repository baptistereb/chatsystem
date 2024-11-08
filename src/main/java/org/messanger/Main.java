package org.messanger;
import org.messanger.controllers.DiscoverNetwork;
import org.messanger.models.NetworkReceiver;
import org.messanger.models.NetworkSender;
import org.messanger.models.User;

import java.util.UUID;

public class Main {
    public static void main(String[] args) throws Exception {
        User me = new User("pseudo", UUID.randomUUID().toString(), "127.0.0.1", 34567);
        User le = new User("Leandro", UUID.randomUUID().toString(), "192.168.40.127", 12345);
        NetworkReceiver Receiver = new NetworkReceiver(12345);
        Receiver.start();
        //DiscoverNetwork discoverNetwork = new DiscoverNetwork(me);
        NetworkSender test = new NetworkSender();
        test.sendMessage("yo le L",le);
    }
}