package org.messanger.data;

import java.util.HashMap;
import java.util.Map;


public class ContactManager {
    private final Map<String, User> contactList = new HashMap<>();

    public void ContactManager() {

    }

    public synchronized void addContact(User user) {
        contactList.put(user.getID(), user);
    }

    public synchronized void removeContact(String uuid) {
        contactList.remove(uuid);
    }

    public synchronized Map<String, User> getContactList() {
        return new HashMap<>(contactList);
    }

    public synchronized User getUserContact(String uuid) {
        return contactList.get(uuid);
    }

    public synchronized boolean isUserKnown(User user) {
       for (User contact : contactList.values()) {
            if ( contact.equals(user) ||
                    (contact.getPort() == user.getPort() && contact.getIP().equals(user.getIP())) ||
                    contact.getUsername().equals(user.getUsername())) {
                return true;
            }
        }
        return false;
    }

    public synchronized void showContacts() {
        System.out.println("Contacts:");
        System.out.println("ID Username IP Port");
        for (Map.Entry<String, User> entry : contactList.entrySet()) {
            System.out.println(entry.getValue().getID() + " " +entry.getValue().getUsername() + " " + entry.getValue().getIP() + " " + entry.getValue().getPort());
        }
    }

    public synchronized void clear() {
        contactList.clear();
    }

    public synchronized void addUniqueContact(User user) {
        if (! this.isUserKnown(user)){
            this.addContact(user);
        }
        this.showContacts();
    }


}