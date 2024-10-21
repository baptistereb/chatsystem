package org.messanger.models;

import static org.junit.jupiter.api.Assertions.*;

class PseudoManagerTest {
    @org.junit.jupiter.api.Test
    void changePseudo() {
        PseudoManager pseudo = new PseudoManager();
        assertDoesNotThrow(() -> pseudo.changePseudo("AAA"));
        assertEquals("AAA", pseudo.getPseudo());
    }
}