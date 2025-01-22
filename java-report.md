# Mess'Anger by MétaViePrivée
## _Chatsystem Report_

## Tech stack
Mess'Anger uses a variety of technologies to function effectively. Below, we outline each tool and protocol used:

- **Maven**: We used Maven because it simplifies project setup and ensures consistent dependency management, which is important for maintaining a robust and scalable project structure.
    - **Log4j**: A library for logging application events and errors. It allows clear separation of Debug, Info, Error, and Trace logs, aiding in efficient debugging and monitoring of the application. Its configurability and reliability make it a pertinent choice for logging. It allow to keep the debug message at a "debug" level and the final user will not see it.
    - **JUnit**: A Java testing framework for unit tests and test automation. JUnit supports rigorous and repeatable testing, ensuring the reliability of application components. That is why we use that framework to the test the workflow.
    - **Swing**: A Java GUI toolkit for building desktop applications with components like buttons, panel, and text fields. Swing provides the necessary components for building user-friendly interfaces.


For contact discovery, we used the UDP protocol to ensure a fast and efficient connection process, enabling users to connect within the application as quickly as possible. While UDP is inherently unreliable, this is mitigated by sending multiple "STILL_HERE" PDUs. Additionally, during username verification, all users send a "WAIT_A_MINUTE_WHO_ARE_YOU" PDU if a username is already taken. This redundancy ensures reliability in a network with 50+ participants, where occasional packet loss does not significantly impact functionality. However, in scenarios with only two users and high packet loss, UDP can pose challenges in guaranteeing the uniqueness of usernames, as it relies heavily on network conditions. The order of PDUs is not critical for this process.
For the chat functionality, we opted for the TCP protocol to guarantee message delivery in the correct order with 99.99% reliability. Unlike real-time applications like video streaming, where speed is paramount, chat services prioritize accuracy and reliability. TCP ensures that no messages are lost and that any sequence of PDUs arrives in the exact order they were sent, making it a perfect fit for this use case.

## Testing policy

The testing process for Mess'Anger was designed to ensure the reliability and functionality of the application. Testing was an important checkpoint in the developpement of our application.
We adopted a layered approach to testing:
- **Unit Testing** : Unit tests were created to validate individual components and methods in isolation, ensuring that each part of the application behaves as expected. These tests were automated using JUnit to streamline the process and catch regressions efficiently. There are some atomic test to esure that the functions of each class work as intended, but also some more complex to test some special cases.
- **Integration Testing**: We tested interactions between various components, such as the communication between the GUI and the backend or between the networking protocols (TCP/UDP) and the application logic. This helped verify that the system works cohesively.
- **End-to-End Testing**: The application was tested as a whole to simulate real-world scenarios. This included verifying user registration, username uniqueness, message sending/receiving, and overall application stability under different network conditions.We tested on communication on computer with different OS like Linux/Windows or even differents networks.
-   **Manual Testing**: Finally, manual testing was conducted to assess the usability and functionality of the user interface. This step also allowed for identifying edge cases that automated tests might not cover. We used a lot the Logger in debug/trace mode to see what was hapening deeply when we use the app

For the unit testing phase, our policy was to test all the network and model classes, as they contain the core functions utilized throughout the project. Ensuring their correct functionality is critical; otherwise, it would be hard to maintain a viable project.

## Highlight

Now, we want to highlight specific parts of our code by reviewing some classes and functions.

First, let's take a look at our class "ContactGarbageCollector":


```java
 public void run() {
        String my_uuid = this.my_uuid;
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                ContactManager contactList = ContactManager.getInstance();
                contactList.updateTTLcontactlist();
                try {
                    UDPSender Sender = new UDPSender(port);
                    Sender.broadcastMessage("STILL_ALIVE "+my_uuid);
                } catch (Exception e) {
                    System.exit(1);
                    throw new RuntimeException(e);
                }
            }
        }, 0, this.ttl_period);
    }
```


This class is responsible for managing the TTL of contacts and sending 'STILL_ALIVE' messages to all contacts. It uses a Timer to schedule periodic tasks, ensuring that the contact list is updated and messages are sent at regular intervals. This approach enhances the application's reliability by verifying that contacts remain active. Additionally, in the DiscoverNetworkController, we can check if a 'STILL_ALIVE' message was received from a contact and update its TTL accordingly. We arbitrarily chose the value of 5 for the max_ttl to facilitate testing of the application. However, the max_ttl and ttl_period can be adjusted to meet specific requirements.


Now, let's review how we designed the GUI for the chat window. let's take a look at the function createForm() in the ChatView class.
    
```java
    titleLabel.setForeground(ThemeManager.getTextColor());
    contactPanel.setBackground(ThemeManager.getBackgroundColor());
```
First, as you can see above, we use the ThemeManager to set the color of the text and the background of the panel. This allows us to easily switch between different themes without changing the code in multiple places. Now we can switch between dark mode, light mode, colorblind mode, and the Matrix easter egg mode using the ThemeManager.
\
As you can see in the code, we designed our window with a main panel that contains the chat history and a side panel that contains the list of contacts. This layout provides a clear and organized view of the chat, making it easy for users to navigate and interact with the application. The chat history is displayed in a scrollable text area, allowing users to view previous messages and scroll through the conversation. The contact list is displayed in a list format, showing the names of all contacts currently online. This design ensures that users can easily identify who is online and initiate conversations with them. The chat window also includes a text field for typing messages and a send button for sending messages to contacts. On the bottom we have the buttons to change the theme of the app, change the username and the language of the app.


Finally now let's see how we implemented the contact panel in the ChatView class.

```java
    if (MessageManager.isConversationRead(user)) {
        statusLabel.setBackground(ThemeManager.getBorderColor());
    } else {
        statusLabel.setBackground(ThemeManager.getAccentColor());
    }
```
Here we use the MessageManager to check if the conversation with a specific user is read or not. If the conversation is read, the status label is set to the border color, indicating that the user has read the messages. If the conversation is unread, the status label is set to the accent color, indicating that there are unread messages. This feature helps users keep track of their conversations and ensures that they do not miss any important messages. The color coding makes it easy for users to identify which conversations need their attention, enhancing the overall user experience.

```java        
    if(user.isMute()) {
        muteSymbol = new JLabel(new ImageIcon(scaledMuteSymbole));
    } else {
        muteSymbol = new JLabel(new ImageIcon(scaledNoMuteSymbole));
    }
```

Here, we use the user object to check whether the user is muted. If the user is muted, the mute symbol is updated to the mute icon. By using an observer, the application can play a sound when a new message is received, unless the user is muted.