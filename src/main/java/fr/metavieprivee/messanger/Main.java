package fr.metavieprivee.messanger;
import fr.metavieprivee.messanger.Discovery.DiscoverNetworkController;
import fr.metavieprivee.messanger.model.MessageManager;
import fr.metavieprivee.messanger.tcpConnections.TCPReceiver;
import fr.metavieprivee.messanger.view.MasterView;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.config.Configurator;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;


public class Main {
    private static final Logger LOGGER = LogManager.getLogger(Main.class);
    private static final int port_clavardage = 31415;

    public static void main(String[] args){
        Configurator.setRootLevel(Level.DEBUG);
        LOGGER.info("Starting ChatSystem application");

        MasterView masterView = new MasterView(1000, 1000, "Mess'Anger - MetaViePrivee");

        TCPReceiver tcpReceiver = new TCPReceiver(port_clavardage);
        tcpReceiver.start();

        tcpReceiver.addObserver(MessageManager::addMessageFromTCP);

        try {
            DiscoverNetworkController discover = new DiscoverNetworkController(port_clavardage);

            discover.addObserver((reason) -> {
                CompletableFuture.runAsync(() -> {
                    try {
                        TimeUnit.MILLISECONDS.sleep(300);
                        masterView.transmitError(reason);
                        masterView.loadWindow("login");
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                });
            });
        } catch (Exception e){
            LOGGER.error(e);
        }
    }
}