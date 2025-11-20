package es.ruben.casfidapp.domain.model;

import java.io.Serializable;

public class NameDomain implements Serializable {
    private final String title;
    private final String first;
    private final String last;

    public NameDomain(String title, String first, String last) {
        this.title = title;
        this.first = first;
        this.last = last;
    }

    public String getTitle() {
        return title;
    }

    public String getFirst() {
        return first;
    }

    public String getLast() {
        return last;
    }
}
