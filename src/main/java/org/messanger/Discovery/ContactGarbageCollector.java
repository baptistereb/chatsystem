package org.messanger.Discovery;

package org.messanger.Discovery;
import org.messanger.data.ContactManager;
import org.messanger.data.User;
import java.io.IOException;
import java.net.*;
        import java.util.UUID;

public class ContactGarbageCollector extends Thread {
    private UDPSender Sender;
    private String my_uuid;
    private final int max_ttl = 4; // 4 cycle before deleting someone from the table

    public ContactGarbageCollector(DiscoverNetwork dn, UDPSender udpSender, String uuid) {
        this.Sender = udpSender;
        this.my_uuid = uuid;
        //dn.getContactList();
    }

    @Override
    public void run() {

    }
}