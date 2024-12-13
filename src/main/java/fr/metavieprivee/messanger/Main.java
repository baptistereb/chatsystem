package fr.metavieprivee.messanger;
import fr.metavieprivee.messanger.Discovery.DiscoverNetworkController;
import fr.metavieprivee.messanger.view.MasterView;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.config.Configurator;

import javax.swing.*;
import java.awt.*;

public class Main {
    private static final Logger LOGGER = LogManager.getLogger(Main.class);

    public static void main(String[] args){
        Configurator.setRootLevel(Level.INFO);
        LOGGER.info("Starting ChatSystem application");

        MasterView masterView = new MasterView(1000, 1000, "Mess'Anger - MetaViePrivee");

        try {
            DiscoverNetworkController discover = new DiscoverNetworkController();
            discover.getContactList().showContacts();

            discover.addObserver((reason) -> {
                masterView.transmitError(reason);
                masterView.loadWindow("login");
            });
        } catch (Exception e){}
    }
}