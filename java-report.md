# Mess'Anger by MétaViePrivée
## _Chatsystem Report_

## Tech stack
Mess'Anger uses a variety of technologies to function effectively. Below, we outline each tool and protocol used, along with the motivation behind its inclusion:

   - **Maven**: A Java-based build, dependency management, and project automation tool. Maven simplifies project setup and ensures consistent dependency management, which is critical for maintaining a robust and scalable project structure.
    - **Log4j**: A Java-based library for logging application events and errors. It allows clear separation of Debug, Info, Error, and Trace logs, aiding in efficient debugging and monitoring of the application. Its configurability and reliability make it a pertinent choice for logging.
    - **JUnit**: A Java testing framework for unit tests and test automation. JUnit supports rigorous and repeatable testing, ensuring the reliability of application components. Its integration with tools like Maven enhances the testing workflow.
    - **Swing**: A Java GUI toolkit for building desktop applications with components like buttons, tables, and text fields. Swing is the standard toolkit for Java-based GUI development and provides the necessary flexibility and components for building user-friendly interfaces.
 

For contact discovery, we used the UDP protocol to ensure a fast and efficient connection process, enabling users to connect within the application as quickly as possible. While UDP is inherently unreliable, this is mitigated by sending multiple "STILL_HERE" PDUs. Additionally, during username verification, all users send a "WAIT_A_MINUTE_WHO_ARE_YOU" PDU if a username is already taken. This redundancy ensures reliability in a network with 50+ participants, where occasional packet loss does not significantly impact functionality. However, in scenarios with only two users and high packet loss, UDP can pose challenges in guaranteeing the uniqueness of usernames, as it relies heavily on network conditions. The order of PDUs is not critical for this process.
For the chat functionality, we opted for the TCP protocol to guarantee message delivery in the correct order with 99.99% reliability. Unlike real-time applications like video streaming, where speed is paramount, chat services prioritize accuracy and reliability. TCP ensures that no messages are lost and that any sequence of PDUs arrives in the exact order they were sent, making it a perfect fit for this use case.

## Testing policy

The testing process for Mess'Anger was designed to ensure the reliability and functionality of the application. Testing was an important checkpoint in the development of our application.
We adopted a layered approach to testing:
- **Unit Testing**: Unit tests were created to validate individual components and methods in isolation, ensuring that each part of the application behaves as expected. These tests were automated using JUnit to streamline the process and catch regressions efficiently. There is some atomic test to ensure that the functions of each class work as intended, but also some more complex to test some special cases.
- **Integration Testing**: We tested interactions between various components, such as the communication between the GUI and the backend or between the networking protocols (TCP/UDP) and the application logic. This helped verify that the system works cohesively.
- **End-to-End Testing**: The application was tested as a whole to simulate real-world scenarios. This included verifying user registration, username uniqueness, message sending/receiving, and overall application stability under different network conditions. We tested on communication with computer with different OS like Linux/Windows or even different networks.
- **Manual Testing**: Finally, manual testing was conducted to assess the usability and functionality of the user interface. This step also allowed for identifying edge cases that automated tests might not cover. We used a lot the Logger in debug/trace mode to see what was happening deeply when we use the app.
