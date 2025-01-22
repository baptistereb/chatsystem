package fr.metavieprivee.messanger.Discovery;

import fr.metavieprivee.messanger.model.ContactManager;
import fr.metavieprivee.messanger.model.User;
import org.junit.jupiter.api.BeforeAll;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DiscoverNetworkTest {
    private static DiscoverNetworkController dnc;
    UDPSender sender = new UDPSender(31338);
    private static ArrayList<String> receivedPacket = new ArrayList<>();
    private static ArrayList<String> refusePseudo = new ArrayList<>();


    @BeforeAll
    static void setup() {
        try {
            dnc = new DiscoverNetworkController(5678);
            dnc.addObserver((reason) -> {
                //ici on a les refus de pseudo normalement
                refusePseudo.add(reason);
            });

            DiscoverNetworkController.Receiver.addObserver((received, origin) -> {
                // Ici on a les messages reçu par le réseaux et lu par DiscoverNetwork
                receivedPacket.add(received);
            });
        } catch (Exception e) {}
    }

    void clearList() {
        receivedPacket.clear();
        refusePseudo.clear();
    }

    @org.junit.jupiter.api.Test
    synchronized void discoverWithKnockKnock() throws Exception {
        clearList();
        sender.sendMessage("KNOCK_KNOCK", "127.0.0.1");
        Thread.sleep(100);
        assertTrue(receivedPacket.contains("KNOCK_KNOCK"));
        assertTrue(receivedPacket.contains("SCREAM_WHO_AM_I 5678 "+ DiscoverNetworkController.getMy_UUID()+" "+ DiscoverNetworkController.getMy_UUID())); // normalement on le reçoit puisqu'envoyé en unicast au même utilisateur
    }

    @org.junit.jupiter.api.Test
    synchronized void screamWhoAmI() throws Exception {
        clearList();
        DiscoverNetworkController.changePseudo("sylv1");
        Thread.sleep(100);

        assertTrue(receivedPacket.contains("SCREAM_WHO_AM_I 5678 "+DiscoverNetworkController.getMy_UUID()+" sylv1"));

        assertTrue(ContactManager.getInstance().getContactList().containsKey(DiscoverNetworkController.getMy_UUID()));
        assertFalse(ContactManager.getInstance().getContactList().containsKey("un_autre_uuid_cette_fois_ci_faux"));
    }
}
