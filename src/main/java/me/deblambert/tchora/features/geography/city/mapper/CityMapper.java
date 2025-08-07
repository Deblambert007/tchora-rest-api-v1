package me.deblambert.tchora.features.geography.city.mapper;

import lombok.AllArgsConstructor;
import me.deblambert.tchora.features.geography.city.dto.responses.CityResponse;
import me.deblambert.tchora.features.geography.city.entities.CityEntity;
import me.deblambert.tchora.features.geography.country.mapper.CountryMapper;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class CityMapper {
    private final CountryMapper countryMapper;

    public CityResponse toDto(CityEntity city) {
        return CityResponse.builder()
                .id(city.getId())
                .name(city.getName())
                .country(countryMapper.toDto(city.getCountry()))
                .build();
    }

}
