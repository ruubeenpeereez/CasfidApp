package es.ruben.casfidapp.domain.model;

import java.io.Serializable;

public class DobDomain implements Serializable {
    private final String date;
    private final int age;

    public DobDomain(String date, int age) {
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
