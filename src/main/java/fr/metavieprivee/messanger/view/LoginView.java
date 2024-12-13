package fr.metavieprivee.messanger.view;

import javax.swing.*;
import java.awt.*;

public class LoginView {
    private JFrame frame;
    private MasterView masterView;

    public LoginView(JFrame frame, MasterView mv) {
        this.frame = frame;
        this.masterView = mv;
    }

    public void createForm() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("CONNECTION", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(5, 0, 5, 0);

        JLabel usernameLabel = new JLabel("Username:");
        JTextField username = new JTextField();
        username.setPreferredSize(new Dimension(200, 30));


        JButton loginButton = new JButton("Login");
        loginButton.setPreferredSize(new Dimension(200, 30));

        constraints.gridx = 0;
        constraints.gridy = 0;
        panel.add(usernameLabel, constraints);
        constraints.gridy = 1;
        panel.add(username, constraints);
        constraints.gridy = 2;
        panel.add(loginButton, constraints);

        frame.add(titleLabel, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.CENTER);
        frame.pack();
        frame.setLocationRelativeTo(null); // Centre la fenêtre sur l'écran
        frame.setVisible(true);

        loginButton.addActionListener(e -> masterView.loadWindow("chat"));
        loginButton.addActionListener(e -> {
            try {
                DiscoverNetworkController.changePseudo(username.getText());
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
            masterView.loadWindow("chat");
        });
    }
}
