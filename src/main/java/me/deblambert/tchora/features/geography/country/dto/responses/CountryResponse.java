package me.deblambert.tchora.features.geography.country.dto.responses;

import lombok.Builder;

@Builder
public record CountryResponse(
        Long id,
        String name
) {
}
