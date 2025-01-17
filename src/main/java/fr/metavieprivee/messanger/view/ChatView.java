package fr.metavieprivee.messanger.view;

import fr.metavieprivee.messanger.Main;
import fr.metavieprivee.messanger.controller.ChatController;
import fr.metavieprivee.messanger.model.*;
import fr.metavieprivee.messanger.tcpConnections.TCPErrorException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.awt.event.ActionListener;
import java.util.Objects;


public class ChatView {
    private final JFrame frame;
    private final MasterView masterView;
    private JPanel centerPanel;
    private static final Logger LOGGER = LogManager.getLogger(ChatView.class);
    private static JTextArea chatHistory;
    private static User user;
    private JPanel userPanel;
    private final Map<User, Boolean> muteNotifications = new HashMap<>(); // État de "mute" par utilisateur
    private static final Color MUTE_COLOR = Color.RED; // Couleur pour un utilisateur en mode "mute"

    private void playNotificationSound(User user) {
        if (Boolean.TRUE.equals(muteNotifications.get(user))) {
            LOGGER.info("Notifications for user {} are muted. No sound played.", user.getUsername());
            return; // Ne rien faire si l'utilisateur est en mode "mute"
        }

        try {
            File soundFile = new File(Objects.requireNonNull(getClass().getClassLoader().getResource("sounds/notification.wav")).toURI());
            Clip clip = AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(soundFile));
            clip.start();
        } catch (Exception e) {
            LOGGER.error("Failed to play notification sound: {}", e.getMessage());
        }
    }

    public ChatView(JFrame frame, MasterView mv) {
        this.frame = frame;
        this.masterView = mv;
        chatHistory =  new JTextArea();
        MessageManager.addObserver(this::reloadWindow);
    }

    private void showContact() {
        userPanel.removeAll();
        userPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        userPanel.setPreferredSize(new Dimension(180, 0));
        Map<String, User> contactList = ContactManager.getInstance().getContactList();

        for (User user : contactList.values()) {
            JLabel statusLabel = new JLabel();
            statusLabel.setOpaque(true);

            // Définir la couleur en fonction de l'état de lecture et de "mute"
            if (Boolean.TRUE.equals(muteNotifications.get(user))) {
                statusLabel.setBackground(MUTE_COLOR); // Rouge si mute
            } else if (MessageManager.isConversationRead(user)) {
                statusLabel.setBackground(ThemeManager.getBorderColor());
            } else {
                statusLabel.setBackground(ThemeManager.getAccentColor());
            }

            statusLabel.setPreferredSize(new Dimension(10, 10));

            // Ajouter un listener pour gérer le clic sur le carré de notification
            statusLabel.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    // Basculer l'état de mute pour cet utilisateur
                    boolean isMuted = Boolean.TRUE.equals(muteNotifications.get(user));
                    muteNotifications.put(user, !isMuted); // Inverse l'état
                    statusLabel.setBackground(!isMuted ? MUTE_COLOR : ThemeManager.getAccentColor()); // Rouge ou normal

                    LOGGER.info("User {} is now {}", user.getUsername(), (!isMuted ? "muted" : "unmuted"));
                }
            });

            JButton userButton = new JButton(user.getUsername());
            userButton.setPreferredSize(new Dimension(150, 30));
            userButton.setBackground(ThemeManager.getBorderColor());
            userButton.setForeground(ThemeManager.getTextColor());
            userButton.setFocusPainted(false);
            userButton.setBorderPainted(false);
            userButton.addActionListener(e -> openConversation(user));

            userPanel.add(statusLabel);
            userPanel.add(userButton);
        }
        userPanel.revalidate();
        userPanel.repaint();
    }


    private void reloadWindow() {
        System.out.println(MessageManager.getInstance());
        if (user != null) {
            chatHistory.setText("");
            SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss");

            MessageManager.getConversation(user).setConversationRead(true);

            for (Message message : MessageManager.getInstance().getMessages(user)) {
                String timestamp = formatter.format(message.getTime());
                LOGGER.debug("Message from: {} at {}: {}", message.getSender().getUsername(), timestamp, message.getContent());
                chatHistory.append("[" + timestamp + "] " + message.getSender().getUsername() + ": " + message.getContent() + "\n");
            }
        }

        Map<String, User> contactList = ContactManager.getInstance().getContactList();
        for (User user : contactList.values()) {
            if (!MessageManager.isConversationRead(user)) {
                playNotificationSound(user); // Jouer un son sauf si l'utilisateur est "muté"
            }
        }

        showContact();
    }


    public void createForm() {
        frame.getContentPane().removeAll();
        frame.revalidate();
        frame.repaint();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Mess-Anger by MetaViePrivée Inc.", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(ThemeManager.getTextColor());
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        JPanel contactPanel = new JPanel();
        contactPanel.setLayout(new BoxLayout(contactPanel, BoxLayout.Y_AXIS));
        contactPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        contactPanel.setBackground(ThemeManager.getBackgroundColor());
        contactPanel.setOpaque(true);

        userPanel = new JPanel();
        userPanel.setBackground(ThemeManager.getBackgroundColor());
        userPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        //contactPanel.add(userPanel);

        showContact();

        centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(ThemeManager.getBorderColor());
        centerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        JLabel defaultLabel = new JLabel(TranslationManager.getTranslation("select_contact"), SwingConstants.CENTER);
        defaultLabel.setForeground(ThemeManager.getTextColor());
        defaultLabel.setFont(new Font("Arial", Font.ITALIC, 16));
        centerPanel.add(defaultLabel, BorderLayout.CENTER);

        JPanel logoutPanel = new JPanel();
        logoutPanel.setBackground(ThemeManager.getBackgroundColor());

        JButton pseudoChangeButton = new JButton(TranslationManager.getTranslation("change_pseudo"));
        pseudoChangeButton.setForeground(ThemeManager.getTextColor());
        pseudoChangeButton.setBackground(ThemeManager.getBorderColor());
        pseudoChangeButton.setBorderPainted(false);
        pseudoChangeButton.setPreferredSize(new Dimension(250, 30));
        pseudoChangeButton.addActionListener(e -> masterView.loadWindow("login"));
        logoutPanel.add(pseudoChangeButton);

        JButton themeButton = new JButton(ThemeManager.getCurrentTheme());
        themeButton.setForeground(ThemeManager.getTextColor());
        themeButton.setBackground(ThemeManager.getBorderColor());
        themeButton.setBorderPainted(false);
        themeButton.setPreferredSize(new Dimension(250, 30));
        logoutPanel.add(themeButton);
        themeButton.addActionListener(e -> {
            ThemeManager.toggleTheme();
            masterView.loadWindow("chat");
        });

        JButton languageButton = new JButton(TranslationManager.getTranslation("change_language"));
        languageButton.setForeground(ThemeManager.getTextColor());
        languageButton.setBackground(ThemeManager.getBorderColor());
        languageButton.setBorderPainted(false);
        languageButton.setPreferredSize(new Dimension(250, 30));
        logoutPanel.add(languageButton);
        languageButton.addActionListener(e -> {
            TranslationManager.toggleLanguage();
            masterView.loadWindow("chat");
        });

        frame.add(titleLabel, BorderLayout.NORTH);
        JScrollPane contactScrollPane = new JScrollPane(userPanel, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        contactScrollPane.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        frame.add(contactScrollPane, BorderLayout.EAST);
        frame.add(centerPanel, BorderLayout.CENTER);
        frame.add(logoutPanel, BorderLayout.SOUTH);
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void openConversation(User user) {
        // Clear the center panel and create a chat interface
        ChatView.user =user;
        centerPanel.removeAll();
        JPanel chatPanel = new JPanel();
        chatPanel.setLayout(new BorderLayout());

        // Chat History
        chatHistory.setEditable(false);
        chatHistory.setFont(new Font("Arial", Font.PLAIN, 14));
        chatHistory.setBackground(ThemeManager.getBorderColor());
        chatHistory.setForeground(ThemeManager.getTextColor());
        chatHistory.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JScrollPane chatScrollPane = new JScrollPane(chatHistory);
        chatScrollPane.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        chatPanel.add(chatScrollPane, BorderLayout.CENTER);

        // Message Input Panel
        JPanel messagePanel = new JPanel(new BorderLayout());
        JTextField messageField = new JTextField();
        messageField.setBackground(ThemeManager.getBorderColor());
        messageField.setForeground(ThemeManager.getTextColor());
        messageField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeManager.getAccentColor(), 2), // Bordure colorée rouge de 2px
                BorderFactory.createEmptyBorder(10, 10, 10, 10) // Espace interne
        ));
        messageField.setFont(new Font("Arial", Font.PLAIN, 14));
        JButton sendButton = new JButton(TranslationManager.getTranslation("send"));
        sendButton.setForeground(ThemeManager.getTextColor());
        sendButton.setBackground(ThemeManager.getAccentColor());
        sendButton.setBorderPainted(false);

        messagePanel.add(messageField, BorderLayout.CENTER);
        messagePanel.add(sendButton, BorderLayout.EAST);
        chatPanel.add(messagePanel, BorderLayout.SOUTH);

        SwingUtilities.invokeLater(messageField::requestFocusInWindow); // pour que si on écrive, on écrive par défaut dans la barre d'écriture

        messageField.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                if (messageField.getText().length() >= 5000 ) // limit textfield to 5000 characters
                    e.consume();
            }
        });

        // Action Listener for Sending Messages
        ActionListener sendMessage = e -> {
            String message = messageField.getText().trim();
            if (!message.isEmpty()) {
                reloadWindow();
                messageField.setText("");

                SwingUtilities.invokeLater(() -> messageField.requestFocusInWindow()); // pour que si on écrive, on écrive par défaut dans la barre d'écriture

                LOGGER.debug("We got :{}", ContactManager.getInstance().getMyUser().getUsername());
                LOGGER.info("Message to: {} : {} from:{}", user.getUsername(), message, ContactManager.getInstance().getMyUser().getUsername());
                try {
                    ChatController.sendMessage(message, user);
                }catch (TCPErrorException ex){
                    //create a popup error
                    JOptionPane.showMessageDialog(frame, TranslationManager.getTranslation("tcp_error_sending_message"), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        messageField.addActionListener(sendMessage);
        sendButton.addActionListener(sendMessage);
        // Add chatPanel to the centerPanel
        centerPanel.add(chatPanel, BorderLayout.CENTER);
        centerPanel.revalidate();
        centerPanel.repaint();

        reloadWindow(); // on actualise la section message

        // Log user interaction
        LOGGER.info("Chatting with: {}", user.getUsername());
    }
}
