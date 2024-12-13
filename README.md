# ~~ChatSystem by des étudiants~~ Mess-Anger by MetaViePrivee Inc.
Decentralized Messaging Application
This project is a decentralized messaging application developed in Java, designed for communication within a local network.

**Features :**
- Peer-to-peer communication without a central server.
- Supports message exchange between multiple users in real-time.
- Easy to set up and use on local networks.

> **Note:** If you want to test the application without compiling the source code, you can download the latest version from the [Releases](https://github.com/insa-4ir-chatsystem/chatsystem-rodriguez-rebillard/releases) section of this repository.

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
```bash
mvn test
```

### Packaging
```bash
mvn clean package
```