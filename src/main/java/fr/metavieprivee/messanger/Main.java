package fr.metavieprivee.messanger;
import fr.metavieprivee.messanger.Discovery.DiscoverNetworkController;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.config.Configurator;

public class Main {
    private static final Logger LOGGER = LogManager.getLogger(Main.class);

    public static void main(String[] args){

        Configurator.setRootLevel(Level.INFO);
        LOGGER.info("Starting ChatSystem application");



        try {
            DiscoverNetworkController discover = new DiscoverNetworkController();
            discover.getContactList().showContacts();
        } catch (Exception e){}
    }
}