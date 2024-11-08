package org.messanger.models;

public class User {
    private String username;
    private final String uuid;
    private String ip;
    private int port;

    public User(String username, String uuid, String ip, int port) {
        this.username = username;
        this.uuid = uuid;
        this.port = port;
        this.ip = ip;
    }

    public String getUsername() {
        return username;
    }

    public String getID() {
        return uuid;
    }

    public String getIP() {
        return ip;
    }

    public int getPort() {
        return port;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
