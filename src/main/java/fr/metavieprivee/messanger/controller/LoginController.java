package fr.metavieprivee.messanger.controller;

import fr.metavieprivee.messanger.Discovery.DiscoverNetworkController;

public class LoginController
{
    public LoginController() {
    }

    public boolean login(String username) {
        try {
            DiscoverNetworkController.changePseudo(username);
            return true;
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }

    }
}
