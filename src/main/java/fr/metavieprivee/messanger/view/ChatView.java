package fr.metavieprivee.messanger.view;

import fr.metavieprivee.messanger.model.ContactManager;

import javax.swing.*;
import java.awt.*;

public class ChatView {
    private JFrame frame;

    public ChatView(JFrame frame) {
        this.frame = frame;

        ContactManager.addObserver(() -> createForm(""));
    }

    public void createForm(String reason) {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Chat", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(5, 0, 5, 0);

        frame.add(titleLabel, BorderLayout.NORTH);
        frame.pack();
        frame.setLocationRelativeTo(null); // Centre la fenêtre sur l'écran
        frame.setVisible(true);
    }
}
