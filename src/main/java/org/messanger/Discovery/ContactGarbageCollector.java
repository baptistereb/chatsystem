package org.messanger.Discovery;

import org.messanger.data.ContactManager;

import java.util.Timer;
import java.util.TimerTask;

public class ContactGarbageCollector extends Thread {
    private String my_uuid;
    private int ttl_period;
    private DiscoverNetworkController dn;

    public ContactGarbageCollector(DiscoverNetworkController dn, String uuid, int ttl_period) {
        this.my_uuid = uuid;
        this.ttl_period = ttl_period;
        this.dn = dn;
    }

    @Override
    public void run() {
        DiscoverNetworkController discovernetwork = this.dn;
        String my_uuid = this.my_uuid;
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                ContactManager contactList = ContactManager.getInstance();
                contactList.updateTTLcontactlist();
                try {
                    discovernetwork.getSender().broadcastMessage("STILL_ALIVE "+my_uuid, discovernetwork.getPort_discovery_reception());
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        }, 0, this.ttl_period);
    }
}
