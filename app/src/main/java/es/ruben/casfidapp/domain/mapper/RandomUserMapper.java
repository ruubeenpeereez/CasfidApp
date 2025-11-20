package es.ruben.casfidapp.domain.mapper;

import java.util.ArrayList;
import java.util.List;

import es.ruben.casfidapp.data.remote.dto.RandomUserDto;
import es.ruben.casfidapp.data.remote.response.RandomUserResponse;
import es.ruben.casfidapp.domain.model.DobDomain;
import es.ruben.casfidapp.domain.model.IdDomain;
import es.ruben.casfidapp.domain.model.LocationDomain;
import es.ruben.casfidapp.domain.model.LoginDomain;
import es.ruben.casfidapp.domain.model.NameDomain;
import es.ruben.casfidapp.domain.model.PictureDomain;
import es.ruben.casfidapp.domain.model.RandomUserDomain;
import es.ruben.casfidapp.domain.model.RegisteredDomain;
import es.ruben.casfidapp.domain.model.StreetDomain;
import es.ruben.casfidapp.domain.model.TimezoneDomain;

public class RandomUserMapper {

    public static List<RandomUserDomain> map(RandomUserResponse randomUserResponse) {
        List<RandomUserDomain> list = new ArrayList<>();

        if (randomUserResponse == null || randomUserResponse.getResults() == null)
            return list;

        for (RandomUserDto dto : randomUserResponse.getResults()) {

            NameDomain name = new NameDomain(
                    dto.nameDto != null ? dto.nameDto.title : "",
                    dto.nameDto != null ? dto.nameDto.first : "",
                    dto.nameDto != null ? dto.nameDto.last : ""
            );

            LocationDomain location = null;
            if (dto.locationDto != null) {
                int streetNumber = dto.locationDto.streetDto != null ? dto.locationDto.streetDto.number : 0;
                String streetName = dto.locationDto.streetDto != null ? dto.locationDto.streetDto.name : "";
                StreetDomain street = new StreetDomain(streetNumber, streetName);

                location = new LocationDomain(
                        street,
                        dto.locationDto.city != null ? dto.locationDto.city : "",
                        dto.locationDto.state != null ? dto.locationDto.state : "",
                        dto.locationDto.country != null ? dto.locationDto.country : "",
                        dto.locationDto.postcode != null ? dto.locationDto.postcode : "",
                        dto.locationDto.timezoneDto != null ?
                                new TimezoneDomain(dto.locationDto.timezoneDto.offset, dto.locationDto.timezoneDto.description)
                                : null
                );
            }

            // Login
            LoginDomain login = null;
            if (dto.loginDto != null) {
                login = new LoginDomain(
                        dto.loginDto.uuid,
                        dto.loginDto.username
                );
            }

            // DOB
            DobDomain dob = null;
            if (dto.dobDto != null) {
                dob = new DobDomain(dto.dobDto.date, dto.dobDto.age);
            }

            // Registered
            RegisteredDomain registered = null;
            if (dto.registeredDto != null) {
                registered = new RegisteredDomain(dto.registeredDto.date, dto.registeredDto.age);
            }

            // ID
            IdDomain id = null;
            if (dto.idDto != null) {
                id = new IdDomain(dto.idDto.name, dto.idDto.value);
            }

            // Picture
            PictureDomain picture = null;
            if (dto.pictureDto != null) {
                picture = new PictureDomain(dto.pictureDto.large, dto.pictureDto.medium, dto.pictureDto.thumbnail);
            }

            String gender = dto.gender != null ? dto.gender : "";
            String email = dto.email != null ? dto.email : "";
            String phone = dto.phoneNumber != null ? dto.phoneNumber : "";
            String cell = dto.cellNumber != null ? dto.cellNumber : "";
            String nationality = dto.nationality != null ? dto.nationality : "";

            list.add(new RandomUserDomain(
                    gender,
                    name,
                    location,
                    email,
                    login,
                    dob,
                    registered,
                    phone,
                    cell,
                    id,
                    picture,
                    nationality
            ));
        }

        return list;
    }
}
