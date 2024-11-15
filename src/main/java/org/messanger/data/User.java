package org.messanger.data;
import java.util.Objects;

public class User {
    private String username;
    private String uuid;
    private String ip;
    private int port;
    private int TTL;

    public User(String username, String uuid, String ip, int port, int ttl) {
        this.username = username;
        this.uuid = uuid;
        this.port = port;
        this.ip = ip;
        this.TTL = ttl;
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

    public int getTTL() {
        return TTL;
    }

    public void minusTTL() {
       this.TTL--;
    }

    public void updateTTL(int ttl) {
        this.TTL=ttl;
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
