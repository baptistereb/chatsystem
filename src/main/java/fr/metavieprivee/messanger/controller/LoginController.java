package fr.metavieprivee.messanger.controller;

import fr.metavieprivee.messanger.Discovery.DiscoverNetworkController;

public class LoginController
{
    public LoginController() {
    }

    public void login(String username) {
        try {
            DiscoverNetworkController.changePseudo(username);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }

    }
}
