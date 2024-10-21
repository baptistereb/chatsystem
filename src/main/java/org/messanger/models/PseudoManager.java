package org.messanger.models;

public class PseudoManager {
    private String pseudo = "";

    public String getPseudo() { return pseudo; }

    public void changePseudo(String pseudo) {
        this.pseudo = pseudo;

        // l'envoyer au serveur ici -> à compléter
    }
}
