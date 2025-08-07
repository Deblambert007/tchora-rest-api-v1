package me.deblambert.tchora.features.geography.city.dto.responses;

import lombok.Builder;
import me.deblambert.tchora.features.geography.country.dto.responses.CountryResponse;

@Builder
public record CityResponse(
        Long id,
        String name,
        CountryResponse country
) {
}
