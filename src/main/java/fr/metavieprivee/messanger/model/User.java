package fr.metavieprivee.messanger.model;
import java.util.Objects;

public class User {
    private String username;
    private String uuid;
    private String ip;
    private int port;
    private int TTL;
    private final int max_ttl = 5;
    private boolean isMute = false;

    public User(String username, String uuid, String ip, int port) {
        this.username = username;
        this.uuid = uuid;
        this.port = port;
        this.ip = ip;
        this.TTL = max_ttl;
    }

    public void mute() { isMute = true; }
    public void unMute() { isMute = false; }
    public boolean isMute() { return isMute; }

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

    public int getTTL() {
        return TTL;
    }

    public void minusTTL() {
       this.TTL--;
    }

    public void updateTTL() {
        this.TTL=this.max_ttl;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    @Override
    public String toString() {
        return uuid + ", " + username + ", " + port + ", " + ip;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        User user = (User) obj;
        return Objects.equals(uuid, user.uuid);
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public void setUuid(String newUuid) {
        this.uuid = newUuid;
    }
}
