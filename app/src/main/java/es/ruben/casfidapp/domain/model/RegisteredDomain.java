package es.ruben.casfidapp.domain.model;

import java.io.Serializable;

public class RegisteredDomain implements Serializable {

    private final String date;
    private final int age;

    public RegisteredDomain(String date, int age) {
        this.date = date;
        this.age = age;
    }

    public String getDate() {
        return date;
    }

    public int getAge() {
        return age;
    }
}
