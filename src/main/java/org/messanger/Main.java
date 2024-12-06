package org.messanger;
import org.messanger.Discovery.DiscoverNetworkController;

public class Main {
    public static void main(String[] args){
        try {
            DiscoverNetworkController discover = new DiscoverNetworkController();
            discover.getContactList().showContacts();
        } catch (Exception e){}
    }
}