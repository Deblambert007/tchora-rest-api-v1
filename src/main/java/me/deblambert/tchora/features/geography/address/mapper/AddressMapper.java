package me.deblambert.tchora.features.geography.address.mapper;

import me.deblambert.tchora.features.geography.address.dto.responses.AddressResponse;
import me.deblambert.tchora.features.geography.address.entities.AddressEntity;
import org.springframework.stereotype.Component;

@Component
public class AddressMapper {

    public AddressResponse toDto(AddressEntity entity) {
        var country = entity.getCountry();
        var city = entity.getCity();

        return AddressResponse.builder()
                .id(entity.getId())
                .street(entity.getStreet())
                .postalCode(entity.getPostalCode())
                .country(country.getName())
                .city(city.getName())
                .build();
    }

}
