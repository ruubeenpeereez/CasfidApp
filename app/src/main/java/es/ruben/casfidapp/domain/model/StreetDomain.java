package es.ruben.casfidapp.domain.model;

import java.io.Serializable;

public class StreetDomain implements Serializable {
    private final int number;
    private final String name;

    public StreetDomain(int number, String name) {
        this.number = number;
        this.name = name;
    }

    public int getNumber() {
        return number;
    }

    public String getName() {
        return name;
    }
}
