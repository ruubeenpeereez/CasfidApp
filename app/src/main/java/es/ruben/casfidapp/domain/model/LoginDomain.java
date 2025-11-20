package es.ruben.casfidapp.domain.model;

import java.io.Serializable;

public class LoginDomain implements Serializable {

    private final String uuid;
    private final String username;


    public LoginDomain(String uuid, String username) {
        this.uuid = uuid;
        this.username = username;

    }

    public String getUuid() {
        return uuid;
    }

    public String getUsername() {
        return username;
    }
}
