package org.messanger.models;

import org.messanger.controllers.ContactManager;

import static org.junit.jupiter.api.Assertions.*;

class ContactManagerTest {
    @org.junit.jupiter.api.Test
    void changePseudo() {
        ContactManager pseudo = new ContactManager();
        assertDoesNotThrow(() -> pseudo.changePseudo("AAA"));
        assertEquals("AAA", pseudo.getPseudo());
    }
}