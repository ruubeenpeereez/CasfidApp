package es.ruben.casfidapp.domain.model;

import java.io.Serializable;

public class LocationDomain implements Serializable {

    private final StreetDomain street;
    private final String city;
    private final String state;
    private final String country;
    private final String postcode;
    private final TimezoneDomain timezone;

    public LocationDomain(StreetDomain street, String city, String state, String country, String postcode, TimezoneDomain timezone) {
        this.street = street;
        this.city = city;
        this.state = state;
        this.country = country;
        this.postcode = postcode;
        this.timezone = timezone;
    }

    public StreetDomain getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public String getCountry() {
        return country;
    }

    public String getPostcode() {
        return postcode;
    }

    public TimezoneDomain getTimezone() {
        return timezone;
    }
}
