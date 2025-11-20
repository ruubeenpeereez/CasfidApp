package es.ruben.casfidapp.domain.model;

import java.io.Serializable;

public class PictureDomain implements Serializable {
    private final String large;
    private final String medium;
    private final String thumbnail;

    public PictureDomain(String large, String medium, String thumbnail) {
        this.large = large;
        this.medium = medium;
        this.thumbnail = thumbnail;
    }

    public String getLarge() {
        return large;
    }

    public String getMedium() {
        return medium;
    }

    public String getThumbnail() {
        return thumbnail;
    }
}
