# ~~ChatSystem by des étudiants~~ Mess-Anger by MetaViePrivee Inc.
Decentralized Messaging Application
This project is a decentralized messaging application developed in Java, designed for communication within a local network.

**Features :**
- Peer-to-peer communication without the need for a central server.
- Supports real-time message exchange between multiple users.
- Easy to set up and use on local networks.
- Available in 4 languages: English, French, Norwegian (Bokmål), and Spanish.
- Offers various themes: Light, Dark, Colorblind, and Matrix.
- Includes notifications (via sound or the interface); you can mute sound notifications for specific users by clicking on an icon.

> **Note:** If you want to try the application without compiling the source code, you can download the latest version from the [Releases](https://github.com/insa-4ir-chatsystem/chatsystem-rodriguez-rebillard/releases) section of this repository.

### Installation
Clone the repository :
```bash
git clone https://github.com/insa-4ir-chatsystem/chatsystem-rodriguez-rebillard
cd chatsystem-rodriguez-rebillard
```
Make sure Maven (>= 17) is installed 
```bash
mvn -version
```

### Compile and execute
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="fr.metavieprivee.messanger.Main"
```

### Testing
> **IN ORDER TO TEST, YOU MUST RUN THE TESTS OR THE PROGRAM, BUT NOT BOTH AT THE SAME TIME**
```bash
mvn clean test
```

### Packaging
```bash
mvn clean package
```
The JAR file compiled with this command will be located in the target directory.
You can now run the program on linux by typing :
```bash
java -jar chatsystem-rodriguez-rebillard-xxxxx-jar-with-dependencies.jar
```
