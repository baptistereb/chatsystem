package fr.metavieprivee.messanger.controller;

import fr.metavieprivee.messanger.Discovery.DiscoverNetworkController;
import org.junit.jupiter.api.BeforeAll;


import static org.junit.jupiter.api.Assertions.*;

class LoginControllerTest {

    @BeforeAll
    static void setup() throws Exception {
        DiscoverNetworkController discoverNetworkController = new DiscoverNetworkController(3232);
        discoverNetworkController.start();
    }

    @org.junit.jupiter.api.Test
    void login() {
        assertDoesNotThrow(() -> new LoginController().login("username"));
    }

    @org.junit.jupiter.api.Test
    void loginThrowsRuntimeException() {
        assertThrows(RuntimeException.class, () -> new LoginController().login(null));
    }

}