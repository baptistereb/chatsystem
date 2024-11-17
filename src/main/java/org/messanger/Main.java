package org.messanger;
import org.messanger.Discovery.DiscoverNetwork;


public class Main {
    public static void main(String[] args){
        try {
            DiscoverNetwork discover = new DiscoverNetwork();
            discover.getContactList().showContacts();
        }catch (Exception e){}
    }
}