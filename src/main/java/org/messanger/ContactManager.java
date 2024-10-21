package org.messanger;

public class ContactManager {
    private String pseudo = "";

    public String getPseudo() { return pseudo; }

    public void changePseudo(String pseudo) {
        this.pseudo = pseudo;

        // l'envoyer au serveur ici -> à compléter
    }
}
