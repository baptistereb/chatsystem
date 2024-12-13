package fr.metavieprivee.messanger.view;

import fr.metavieprivee.messanger.Discovery.DiscoverNetworkController;

import javax.swing.*;
import java.awt.*;

public class MasterView {
    private int width;
    private int height;
    private JFrame frame = new JFrame("Default");
    private LoginView loginView;
    private ChatView chatView;
    private String reason = "";


    public MasterView(int width, int height, String title){

        this.width = width;
        this.height = height;

        loginView = new LoginView(this.frame, this);
        chatView = new ChatView(this.frame, this);

        createWindow();
        setTitle(title);

        loadWindow("login");
    }

    private void createWindow() {
        this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.frame.setPreferredSize(new Dimension(this.width, this.height));
        this.frame.pack();
        this.frame.setVisible(true);
    }

    private void setTitle(String name) {
        this.frame.setTitle(name);
    }

    public void loadWindow(String window) {
        this.frame.getContentPane().removeAll(); // Supprime tout le contenu de la fenêtre
        this.frame.revalidate();                 // Redessine la fenêtre pour appliquer les changements
        this.frame.repaint();                    // Rafraîchit l'affichage de la fenêtre
        if(window.equals("login")) {
            this.loginView.createForm(reason);
            this.reason = "";
        } else if(window.equals("chat")) {
            this.chatView.createForm(reason);
            this.reason = "";
        }
    }

    public void transmitError(String _reason) {
        this.reason = _reason;
    }
}
