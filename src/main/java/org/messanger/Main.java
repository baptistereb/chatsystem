package org.messanger;
import org.messanger.controllers.DiscoverNetwork;
import org.messanger.models.NetworkReceiver;
import org.messanger.models.User;

import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        User me = new User("pseudo", UUID.randomUUID().toString(), "127.0.0.1", 34567);
        NetworkReceiver Receiver = new NetworkReceiver(12345);
        Receiver.start();
        DiscoverNetwork discoverNetwork = new DiscoverNetwork(me);
    }
}