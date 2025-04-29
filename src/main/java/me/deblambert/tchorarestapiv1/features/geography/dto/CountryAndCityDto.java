package me.deblambert.tchorarestapiv1.features.geography.dto;

import java.util.List;


public record CountryAndCityDto(
        String name,
        List<String> cities
) {
}
