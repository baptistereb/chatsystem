package fr.metavieprivee.messanger.model;

import fr.metavieprivee.messanger.Discovery.DiscoverNetworkController;
import fr.metavieprivee.messanger.Main;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ContactManager {

    private static final ContactManager INSTANCE = new ContactManager();

    public static ContactManager getInstance() {
        return INSTANCE;
    }

    ConcurrentHashMap<String, User> contactList = new ConcurrentHashMap<>();

    private static final Logger LOGGER = LogManager.getLogger(ContactManager.class);

    // observer
    private static final List<ContactManager.Observer> observers = new ArrayList<>();
    public interface Observer {
        void updateContactListHandler();
    }
    public static void addObserver(ContactManager.Observer obs) {
        synchronized (observers) {
            observers.add(obs);
        }
    }


    public synchronized void addContact(User user) {
        contactList.put(user.getID(), user);
        LOGGER.info(showContacts());
        synchronized (observers) {
            for (ContactManager.Observer obs : observers) {
                obs.updateContactListHandler();
            }
        }
    }

    public synchronized void removeContact(String uuid) {
        contactList.remove(uuid);
        LOGGER.info(showContacts());
        synchronized (observers) {
            for (ContactManager.Observer obs : observers) {
                obs.updateContactListHandler();
            }
        }
    }

    public synchronized Map<String, User> getContactList() {
        return new HashMap<>(contactList);
    }

    public synchronized User getUserContact(String uuid) {
        return contactList.get(uuid);
    }

    public synchronized boolean isUserKnown(User user) throws AlreadyTakenUsernameException {
        for (User contact : contactList.values()) {
            if (contact.getUsername().equals(user.getUsername())) {
                if (contact.equals(user)) {
                    //meme personne , on update l'ip/port dans le doute
                    updateIPPort(contact.getID(), user.getIP(), user.getPort());
                    return true;
                } else {
                    //Quelqu'un d'autre essaye de prendre un pseudo déjà pris
                    throw new AlreadyTakenUsernameException("Username already taken");
                }
            }
        }
        for (User contact : contactList.values()) {
            //pas le meme pseudo
            if (contact.equals(user)) {
                //meme personne , on update l'ip/port+ username dans le doute
                updateIPPort(contact.getID(), user.getIP(), user.getPort());
                updateUsername(contact.getID(), user.getUsername());
                return true;
            } else if (contact.getIP().equals(user.getIP()) && contact.getPort() == user.getPort()) {
                //Autre session sur meme IP meme Port
                updateUuid(user.getIP(), user.getPort(), user.getID());
                updateUsername(user.getID(), user.getUsername());
                return true;
            }
        }
        return false;
    }

    public synchronized  void updateUsername(String uuid, String username) {
        User user = getUserContact(uuid);
        user.setUsername(username);
        LOGGER.info(showContacts());
        synchronized (observers) {
            for (ContactManager.Observer obs : observers) {
                obs.updateContactListHandler();
            }
        }
    }

    public synchronized  void updateIPPort(String uuid, String ip, int port) {
        User user = getUserContact(uuid);
        user.setIp(ip);
        user.setPort(port);
        LOGGER.info(showContacts());
        synchronized (observers) {
            for (ContactManager.Observer obs : observers) {
                obs.updateContactListHandler();
            }
        }
    }

    public synchronized  void updateUuid(String IP, int port, String newUuid) {
        for (User user : contactList.values()) {
            if (user.getIP().equals(IP) && user.getPort() == port) {
                contactList.remove(user.getID());
                contactList.put(newUuid, user);
                user.setUuid(newUuid);
                LOGGER.info(showContacts());
            }
        }
        synchronized (observers) {
            for (ContactManager.Observer obs : observers) {
                obs.updateContactListHandler();
            }
        }
    }

    public synchronized String showContacts() {
        StringBuilder out = new StringBuilder("\n--------------------------------- CONTACT LIST ---------------------------------\n");
        out.append("ID                                   | TTL | IP           | Port  | Username\n");
        out.append("--------------------------------------------------------------------------------\n");
        for (Map.Entry<String, User> entry : contactList.entrySet()) {
            out.append(entry.getValue().getID()).append(" |  ").append(entry.getValue().getTTL()).append("  | ").append(entry.getValue().getIP()).append(" | ").append(entry.getValue().getPort()).append(" | ").append(entry.getValue().getUsername()).append("\n");
        }
        out.append("--------------------------------------------------------------------------------\n");
        return out.toString();
    }

    public synchronized void addUniqueContact(User user) throws AlreadyTakenUsernameException {
        if (! this.isUserKnown(user)){
            this.addContact(user);
        }
    }

    public synchronized void updateTTLcontactlist() {
        for (User user : contactList.values()) {
            user.minusTTL();
            if (user.getTTL() <= 0) {
                removeContact(user.getID());
            }
        }
    }

    public synchronized  void updateTTL(String uuid) {
        User user = getUserContact(uuid);
        if (user != null) {
            user.updateTTL();
        }
    }

    public User getMyUser(){
        return this.getUserContact(DiscoverNetworkController.getMy_UUID());
    }
}