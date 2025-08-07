package me.deblambert.tchora.features.geography.city.service;

import lombok.AllArgsConstructor;
import me.deblambert.tchora.features.geography.city.dto.responses.CityResponse;
import me.deblambert.tchora.features.geography.city.mapper.CityMapper;
import me.deblambert.tchora.features.geography.city.repository.CityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CityService {
    private final CityRepository cityRepository;
    private final CityMapper cityMapper;

    public List<CityResponse> getCities() {
        var cities = this.cityRepository.findAll();
        return cities.stream()
                .map(cityMapper::toDto)
                .toList();
    }

    public List<CityResponse> getCitiesByCountryId(Long countryId) {
        var cities = this.cityRepository.findAllByCountryId(countryId);
        return cities.stream()
                .map(cityMapper::toDto)
                .toList();
    }

}
