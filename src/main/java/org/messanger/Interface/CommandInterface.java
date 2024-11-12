package org.messanger.Interface;

import org.messanger.Discovery.DiscoverNetwork;
import org.messanger.data.ContactManager;

import java.io.IOException;
import java.util.Scanner;

public class CommandInterface {
    private DiscoverNetwork discoverNetwork;
    private  ContactManager contactManager;

    public CommandInterface() throws Exception {
        clearScreen();
        System.out.println("Bienvenue dans Messanger le systeme de message qui calme votre énervement! Pour commencer indiquez nous qui vous êtes.");
        discoverNetwork = new DiscoverNetwork();
        contactManager = discoverNetwork.getContactList();
    }


    public void start() throws Exception {

        Scanner scanner = new Scanner(System.in);
        String command;
        System.out.println("Bienvenue dans l'interface de commande ! Tapez 'help' pour voir les commandes disponibles.");

        while (true) {
            System.out.print("> ");
            command = scanner.nextLine().trim();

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

    // Change le pseudo de l'utilisateur en utilisant DiscoverNetwork
    private void changePseudo() throws Exception {
        discoverNetwork.askPseudo();
    }
    // Affiche la liste des contacts en utilisant ContactManager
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
