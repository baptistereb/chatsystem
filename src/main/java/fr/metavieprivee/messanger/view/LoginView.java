package fr.metavieprivee.messanger.view;

import fr.metavieprivee.messanger.controller.LoginController;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginView {
    private final JFrame frame;
    private final MasterView masterView;
    private final LoginController loginController= new LoginController();
    public LoginView(JFrame frame, MasterView mv) {
        this.frame = frame;
        this.masterView = mv;
    }

    public void createForm(String reason) {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel(TranslationManager.getTranslation("connection"), SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(ThemeManager.getTextColor());
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(ThemeManager.getBorderColor());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(5, 0, 5, 0);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(ThemeManager.getBackgroundColor());

        JButton themeButton = new JButton(ThemeManager.getCurrentTheme());
        themeButton.setForeground(ThemeManager.getTextColor());
        themeButton.setBackground(ThemeManager.getBorderColor());
        themeButton.setBorderPainted(false);
        themeButton.setPreferredSize(new Dimension(250, 30));
        buttonPanel.add(themeButton);

        themeButton.addActionListener(e -> {
            ThemeManager.toggleTheme();
            masterView.loadWindow("login");
        });

        JButton languageButton = new JButton(TranslationManager.getTranslation("change_language"));
        languageButton.setForeground(ThemeManager.getTextColor());
        languageButton.setBackground(ThemeManager.getBorderColor());
        languageButton.setBorderPainted(false);
        languageButton.setPreferredSize(new Dimension(250, 30));
        buttonPanel.add(languageButton);

        languageButton.addActionListener(e -> {
            TranslationManager.toggleLanguage();
            masterView.loadWindow("login");
        });


        JLabel usernameLabel = new JLabel(TranslationManager.getTranslation("username"));
        usernameLabel.setForeground(ThemeManager.getTextColor());
        JTextField username = new JTextField();
        username.setForeground(ThemeManager.getTextColor());
        username.setBackground(ThemeManager.getBackgroundColor());
        username.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        username.setPreferredSize(new Dimension(200, 30));

        JButton loginButton = new JButton(TranslationManager.getTranslation("connection_minuscule"));
        loginButton.setForeground(ThemeManager.getTextColor());
        loginButton.setBackground(ThemeManager.getBackgroundColor());
        loginButton.setBorderPainted(false);
        loginButton.setPreferredSize(new Dimension(200, 30));


        JLabel failedLabel = new JLabel(reason);
        failedLabel.setForeground(ThemeManager.getAccentColor());

        constraints.gridx = 0;
        constraints.gridy = 0;
        panel.add(usernameLabel, constraints);
        constraints.gridy = 1;
        panel.add(username, constraints);
        constraints.gridy = 2;
        panel.add(loginButton, constraints);
        constraints.gridy = 3;
        panel.add(failedLabel, constraints);

        SwingUtilities.invokeLater(() -> username.requestFocusInWindow()); // pour que si on écrive, on écrive par défaut dans la barre d'écriture

        frame.add(titleLabel, BorderLayout.NORTH);
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.add(panel, BorderLayout.CENTER);
        frame.pack();
        frame.setLocationRelativeTo(null); // Centre la fenêtre sur l'écran
        frame.setVisible(true);

        loginButton.addActionListener(e -> {
            loginController.login(username.getText());
            masterView.loadWindow("chat");
        });


        frame.getRootPane().setDefaultButton(loginButton);
    }
}
