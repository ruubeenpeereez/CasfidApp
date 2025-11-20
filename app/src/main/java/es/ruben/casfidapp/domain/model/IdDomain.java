package es.ruben.casfidapp.domain.model;

import java.io.Serializable;

public class IdDomain implements Serializable {
    private final String name;
    private final String value;

    public IdDomain(String name, String value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public String getValue() {
        return value;
    }
}
