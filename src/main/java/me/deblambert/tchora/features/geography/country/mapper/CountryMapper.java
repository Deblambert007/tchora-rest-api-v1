package me.deblambert.tchora.features.geography.country.mapper;

import me.deblambert.tchora.features.geography.country.dto.responses.CountryResponse;
import me.deblambert.tchora.features.geography.country.entities.CountryEntity;
import org.springframework.stereotype.Component;

@Component
public class CountryMapper {

    public CountryResponse toDto(CountryEntity entity) {
        return CountryResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .build();
    }

}
