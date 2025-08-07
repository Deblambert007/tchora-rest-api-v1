package me.deblambert.tchora.features.geography.dto;

import java.util.List;

public record CountryAndCityDto(
        String name,
        List<String> cities
) {
}
