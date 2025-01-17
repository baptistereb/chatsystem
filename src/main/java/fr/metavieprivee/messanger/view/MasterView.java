package fr.metavieprivee.messanger.view;

import fr.metavieprivee.messanger.Main;
import fr.metavieprivee.messanger.model.ContactManager;
import javax.swing.*;
import java.awt.*;
import java.util.Objects;

public class MasterView {
    private final int width;
    private final int height;
    private final JFrame frame = new JFrame("Default");
    private final LoginView loginView;
    private final ChatView chatView;
    private String reason = "";
    private String actualWindow = "";

    public MasterView(int width, int height, String title){

        this.width = width;
        this.height = height;


        loginView = new LoginView(this.frame, this);
        chatView = new ChatView(this.frame, this);

        createWindow();
        setTitle(title);

        loadWindow("login");

        ContactManager.addObserver(() -> {
            if(actualWindow.equals("chat")){
                this.chatView.showContact();
            }
        });
    }

    private void createWindow() {
        ImageIcon icon = new ImageIcon(Objects.requireNonNull(Main.class.getClassLoader().getResource("images/png-clipart-emoji-faces-angry.png")));
        frame.setIconImage(icon.getImage());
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
        frame.getContentPane().setBackground(ThemeManager.getBackgroundColor());
        if(window.equals("login")) {
            actualWindow = "login";
            this.loginView.createForm(reason);
            this.reason = "";
        } else if(window.equals("chat")) {
            actualWindow = "chat";
            this.chatView.createForm();
        }
    }

    public void transmitError(String _reason) {
        this.reason = _reason;
    }


}
