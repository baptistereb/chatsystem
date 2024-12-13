package fr.metavieprivee.messanger.Discovery;

import fr.metavieprivee.messanger.model.ContactManager;

import java.util.Timer;
import java.util.TimerTask;

public class ContactGarbageCollector extends Thread {
    private String my_uuid;
    private int ttl_period;
    private DiscoverNetworkController dn;
    private final int port;

    public ContactGarbageCollector(int port, String uuid, int ttl_period) {
        this.my_uuid = uuid;
        this.ttl_period = ttl_period;
        this.port = port;
    }

    @Override
    public void run() {
        String my_uuid = this.my_uuid;
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                ContactManager contactList = ContactManager.getInstance();
                contactList.updateTTLcontactlist();
                try {
                    UDPSender Sender = new UDPSender(port);
                    Sender.broadcastMessage("STILL_ALIVE "+my_uuid);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        }, 0, this.ttl_period);
    }
}
