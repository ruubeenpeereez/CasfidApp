package es.ruben.casfidapp.domain.model;

import java.io.Serializable;

public class TimezoneDomain implements Serializable {

    private final String offset;
    private final String description;

    public TimezoneDomain(String offset, String description) {
        this.offset = offset;
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public String getOffset() {
        return offset;
    }
}
