package org.messanger.controllers;
import org.messanger.models.User;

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

    public synchronized boolean isUserKnown(String uuid) {
        return contactList.containsKey(uuid);
    }

}