package fr.metavieprivee.messanger.view;

import fr.metavieprivee.messanger.Discovery.DiscoverNetworkController;
import fr.metavieprivee.messanger.controller.ChatController;
import fr.metavieprivee.messanger.model.ContactManager;
import fr.metavieprivee.messanger.model.Message;
import fr.metavieprivee.messanger.model.MessageManager;
import fr.metavieprivee.messanger.model.User;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.swing.*;
import java.awt.*;
import java.util.Map;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class ChatView {
    private JFrame frame;
    private MasterView masterView;
    private JPanel centerPanel;
    private static final Logger LOGGER = LogManager.getLogger(ModuleLayer.Controller.class);

    public ChatView(JFrame frame, MasterView mv) {
        this.frame = frame;
        this.masterView = mv;
    }

    public void createForm() {
        frame.getContentPane().removeAll();
        frame.revalidate();
        frame.repaint();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Mess-Anger by MetaViePrivée Inc.", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        JPanel contactPanel = new JPanel();
        contactPanel.setLayout(new BoxLayout(contactPanel, BoxLayout.Y_AXIS));
        contactPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        contactPanel.setBackground(new Color(240, 240, 240));

        ContactManager contactManager = ContactManager.getInstance();
        Map<String, User> contactList = contactManager.getContactList();

        for (User user : contactList.values()) {
            JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            userPanel.setBackground(new Color(240, 240, 240));

            JLabel statusLabel = new JLabel();
            statusLabel.setOpaque(true);
            statusLabel.setBackground(Color.GREEN);
            statusLabel.setPreferredSize(new Dimension(10, 10));

            JButton userButton = new JButton(user.getUsername());
            userButton.setPreferredSize(new Dimension(150, 30));
            userButton.addActionListener(e -> openConversation(user));

            userPanel.add(statusLabel);
            userPanel.add(userButton);
            contactPanel.add(userPanel);
        }

        centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(Color.WHITE);

        JLabel defaultLabel = new JLabel("Select a contact to start chatting", SwingConstants.CENTER);
        defaultLabel.setFont(new Font("Arial", Font.ITALIC, 16));
        centerPanel.add(defaultLabel, BorderLayout.CENTER);

        JPanel logoutPanel = new JPanel();
        JButton pseudoChangeButton = new JButton("Change Pseudo");
        pseudoChangeButton.setMinimumSize(new Dimension(150, 30));
        pseudoChangeButton.addActionListener(e -> masterView.loadWindow("login"));
        logoutPanel.add(pseudoChangeButton);

        frame.add(titleLabel, BorderLayout.NORTH);
        frame.add(new JScrollPane(contactPanel), BorderLayout.EAST);
        frame.add(centerPanel, BorderLayout.CENTER);
        frame.add(logoutPanel, BorderLayout.SOUTH);
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void openConversation(User user) {
        // Clear the center panel and create a chat interface
        centerPanel.removeAll();

        JPanel chatPanel = new JPanel();
        chatPanel.setLayout(new BorderLayout());

        // Chat History
        JTextArea chatHistory = new JTextArea();
        chatHistory.setEditable(false);
        chatHistory.setFont(new Font("Arial", Font.PLAIN, 14));
        chatHistory.setLineWrap(true);
        chatHistory.setWrapStyleWord(true);
        JScrollPane chatScrollPane = new JScrollPane(chatHistory);
        chatPanel.add(chatScrollPane, BorderLayout.CENTER);

        // Message Input Panel
        JPanel messagePanel = new JPanel(new BorderLayout());
        JTextField messageField = new JTextField();
        messageField.setFont(new Font("Arial", Font.PLAIN, 14));
        JButton sendButton = new JButton("Send");
        JButton reloadButton = new JButton("Reload");

        messagePanel.add(messageField, BorderLayout.CENTER);
        messagePanel.add(sendButton, BorderLayout.EAST);
        messagePanel.add(reloadButton, BorderLayout.WEST);
        chatPanel.add(messagePanel, BorderLayout.SOUTH);


        //Diplaying message history of message manager and refreshing it
        ActionListener reloadMessage = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //Clean Jtextfield
                chatHistory.setText("");
                for (Message message : MessageManager.getInstance().getMessages(user)) {
                    LOGGER.debug("Message from: " + user.getUsername() + " : " + message.getContent());
                    if (message.getSender().equals(user)) {
                        chatHistory.append(user.getUsername() + ": " + message.getContent() + "\n");
                    } else {
                        chatHistory.append("You: " + message.getContent() + "\n");
                    }
                }
            }
        };

        // Action Listener for Sending Messages
        ActionListener sendMessage = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String message = messageField.getText().trim();
                if (!message.isEmpty()) {
                    chatHistory.append("You: " + message + "\n");
                    messageField.setText("");
                    MessageManager.addMessage(message,ContactManager.getInstance().getMyUser(), user);
                    LOGGER.info("Message to: " + user.getUsername() + " : " + message + " from:" + ContactManager.getInstance().getMyUser().getUsername());
                    ChatController.sendMessage(message, user);
                }
            }
        };
        messageField.addActionListener(sendMessage);
        sendButton.addActionListener(sendMessage);
        reloadButton.addActionListener(reloadMessage);
        // Add chatPanel to the centerPanel
        centerPanel.add(chatPanel, BorderLayout.CENTER);
        centerPanel.revalidate();
        centerPanel.repaint();

        // Log user interaction
        LOGGER.info("Chatting with: " + user.getUsername());
    }
}
