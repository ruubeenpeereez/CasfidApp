package es.ruben.casfidapp.domain.model;

import java.io.Serializable;

public class RandomUserDomain implements Serializable {
    private final String gender;
    private final NameDomain name;
    private final LocationDomain location;
    private final String email;
    private final LoginDomain login;
    private final DobDomain dob;
    private final RegisteredDomain registered;
    private final String phoneNumber;
    private final String cellNumber;
    private final IdDomain id;
    private final PictureDomain picture;
    private final String nationality;

    public RandomUserDomain(String gender, NameDomain name, LocationDomain location, String email, LoginDomain login, DobDomain dob, RegisteredDomain registered, String phoneNumber, String cellNumber, IdDomain id, PictureDomain picture, String nationality) {
        this.gender = gender;
        this.name = name;
        this.location = location;
        this.email = email;
        this.login = login;
        this.dob = dob;
        this.registered = registered;
        this.phoneNumber = phoneNumber;
        this.cellNumber = cellNumber;
        this.id = id;
        this.picture = picture;
        this.nationality = nationality;
    }

    public String getGender() {
        return gender;
    }

    public NameDomain getName() {
        return name;
    }

    public LocationDomain getLocation() {
        return location;
    }

    public String getEmail() {
        return email;
    }

    public LoginDomain getLogin() {
        return login;
    }

    public DobDomain getDob() {
        return dob;
    }

    public RegisteredDomain getRegistered() {
        return registered;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getCellNumber() {
        return cellNumber;
    }

    public IdDomain getId() {
        return id;
    }

    public PictureDomain getPicture() {
        return picture;
    }

    public String getNationality() {
        return nationality;
    }
}
