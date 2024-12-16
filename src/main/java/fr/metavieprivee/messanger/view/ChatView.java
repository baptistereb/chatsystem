package fr.metavieprivee.messanger.view;

import fr.metavieprivee.messanger.model.ContactManager;
import fr.metavieprivee.messanger.model.User;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class ChatView {
    private JFrame frame;
    private int i ;
    private MasterView masterView;

    public ChatView(JFrame frame, MasterView mv) {
        this.frame = frame;
        this.masterView = mv;
    }

    public void createForm() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Chat", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(5, 0, 5, 0);



        ContactManager contactManager =ContactManager.getInstance();
        Map<String, User> contactlist = contactManager.getContactList();
        i=0;
        for (User user : contactlist.values()) {
            JButton contactLabel = new JButton(user.getUsername());
            contactLabel.setPreferredSize(new Dimension(200, 30));
            constraints.gridx = 0;
            constraints.gridy = i;
            panel.add(contactLabel, constraints);
            i++;
        }

        JPanel logoutPanel = new JPanel();
        JButton pseudoChangeButton = new JButton("Change Pseudo");
        pseudoChangeButton.setPreferredSize(new Dimension(200, 30));
        pseudoChangeButton.addActionListener(e -> masterView.loadWindow("login"));
        logoutPanel.add(pseudoChangeButton);

        frame.add(titleLabel, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.CENTER);
        frame.add(logoutPanel, BorderLayout.SOUTH);
        frame.pack();
        frame.setLocationRelativeTo(null); // Centre la fenêtre sur l'écran
        frame.setVisible(true);
    }
}
