package es.ruben.casfidapp.data.remote.dto;

import com.google.gson.annotations.SerializedName;

public class RandomUserDto {
    @SerializedName("gender")
    public String gender;

    @SerializedName("name")
    public NameDto nameDto;

    @SerializedName("location")
    public LocationDto locationDto;

    @SerializedName("email")
    public String email;

    @SerializedName("login")
    public LoginDto loginDto;

    @SerializedName("dob")
    public DobDto dobDto;

    @SerializedName("registered")
    public RegisteredDto registeredDto;

    @SerializedName("phone")
    public String phoneNumber;

    @SerializedName("cell")
    public String cellNumber;

    @SerializedName("id")
    public IdDto idDto;

    @SerializedName("picture")
    public PictureDto pictureDto;

    @SerializedName("nat")
    public String nationality;

}
