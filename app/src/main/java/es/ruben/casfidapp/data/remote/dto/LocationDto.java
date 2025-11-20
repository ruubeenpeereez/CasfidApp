package es.ruben.casfidapp.data.remote.dto;

import com.google.gson.annotations.SerializedName;

public class LocationDto {
    @SerializedName("street")
    public StreetDto streetDto;
    public String city;
    public String state;
    public String country;
    public String postcode;
    @SerializedName("timezone")
    public TimezoneDto timezoneDto;

}

