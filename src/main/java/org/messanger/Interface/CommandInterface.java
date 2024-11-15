package org.messanger.Interface;

import org.jline.reader.impl.completer.StringsCompleter;
import org.jline.reader.impl.history.DefaultHistory;
import org.messanger.Discovery.DiscoverNetwork;
import org.messanger.data.ContactManager;

import java.io.IOException;
import java.util.*;
import org.jline.reader.*;
import java.util.concurrent.CountDownLatch;

public class CommandInterface {
    private DiscoverNetwork discoverNetwork;
    private ContactManager contactManager;
    private final LineReader reader;
    private final History history;

    public CommandInterface() throws Exception {
        clearScreen();
        System.out.println("Welcome to Messanger, the message system that calms your nerves! Start by telling us who you are.");

        // Créer un CountDownLatch pour attendre que le pseudo soit validé
        CountDownLatch latch = new CountDownLatch(1);

        // Passer le latch à DiscoverNetwork
        discoverNetwork = new DiscoverNetwork(latch);

        // Attendre que l'utilisateur ait choisi un pseudo valide
        latch.await();  // Bloque l'exécution jusqu'à ce que le pseudo soit validé

        List<String> commands = Arrays.asList("help", "changepseudo", "showlist", "exit", "clear");

        contactManager = discoverNetwork.getContactList();
        this.history = new DefaultHistory();
        Completer completer = new StringsCompleter(commands);
        this.reader = LineReaderBuilder.builder()
                .history(history)
                .completer(completer)
                .build();
    }

    public void start() {
        String command;
        //clearScreen();
        System.out.println("Welcome to the command interface! Type ‘help’ to see the commands available.");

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
                        System.out.println("Error while changing pseudo : " + e.getMessage());
                    }
                    break;

                case "showlist":
                    showContactList();
                    break;

                case "exit":
                    System.out.println("Exiting....");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Unknown command. Type 'help' to see all the commands.");
            }
        }
    }

    // Affiche la liste des commandes disponibles
    private void displayHelp() {
        String out = "List of available commands:\n";
        out += "  help         - Displays this list of commands\n";
        out += "  changepseudo - Changes your current nickname\n";
        out += "  showlist     - Displays the list of contacts\n";
        out += "  clear        - Clears the screen\n";
        out += "  exit         - Exits the application\n";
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
            System.out.println("Impossible to clear.");
        }
    }
}
