package org.messanger.Interface;

import org.jline.reader.impl.completer.StringsCompleter;
import org.jline.reader.impl.history.DefaultHistory;
import org.messanger.Discovery.DiscoverNetwork;
import org.messanger.data.ContactManager;

import java.io.IOException;
import java.util.*;

import org.jline.reader.*;

public class CommandInterface {
    private DiscoverNetwork discoverNetwork;
    private  ContactManager contactManager;
    private final LineReader reader;
    private final History history;


    public CommandInterface() throws Exception {
        clearScreen();
        System.out.println("Bienvenue dans Messanger le systeme de message qui calme votre énervement! Pour commencer indiquez nous qui vous êtes.");
        discoverNetwork = new DiscoverNetwork();

        List<String> commands = Arrays.asList("help", "changepseudo", "showlist", "exit","clear");

        contactManager = discoverNetwork.getContactList();
        this.history = new DefaultHistory();
        Completer completer = new StringsCompleter(commands);
        this.reader = LineReaderBuilder.builder()
                .history(history)
                .completer(completer)
                .build();
    }


    public void start() throws Exception {

        String command;
        clearScreen();
        System.out.println("Bienvenue dans l'interface de commande ! Tapez 'help' pour voir les commandes disponibles.");

        while (true) {
            command = reader.readLine("> ").trim();

            switch (command.toLowerCase()) {
                case "clear":
                    clearScreen();
                    break;

                case "help":
                    displayHelp();
                    break;

                case "changepseudo":
                    try {
                        changePseudo();
                    } catch (Exception e) {
                        System.out.println("Erreur lors du changement de pseudo : " + e.getMessage());
                    }
                    break;

                case "showlist":
                    showContactList();
                    break;

                case "exit":
                    System.out.println("Fermeture de l'application.");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Commande inconnue. Tapez 'help' pour voir les commandes disponibles.");
            }
        }
    }

    // Affiche la liste des commandes disponibles
    private void displayHelp() {
        String out = "Liste des commandes disponibles :\n";
        out+="  help         - Affiche cette liste de commandes\n";
        out+="  changepseudo - Change votre pseudo actuel\n";
        out+="  showlist     - Affiche la liste des contacts\n";
        out+="  clear        - Nettoie l'écran\n";
        out+="  exit         - Quitte l'application\n";
        System.out.println(out);
    }

  private void changePseudo() throws Exception {
        discoverNetwork.askPseudo();
    }

    private void showContactList() {
        contactManager.showContacts();
    }

    private void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (IOException | InterruptedException ex) {
            System.out.println("Impossible de nettoyer l'écran.");
        }
    }
}
