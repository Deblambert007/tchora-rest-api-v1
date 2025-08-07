package me.deblambert.tchora.features.geography.country.service;

import lombok.AllArgsConstructor;
import me.deblambert.tchora.features.geography.country.dto.responses.CountryResponse;
import me.deblambert.tchora.features.geography.country.mapper.CountryMapper;
import me.deblambert.tchora.features.geography.country.repository.CountryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CountryService {
    private final CountryRepository countryRepository;
    private final CountryMapper countryMapper;

    public List<CountryResponse> getAllCountries() {
        var cities = this.countryRepository.findAll();
        return cities.stream()
                .map(countryMapper::toDto)
                .toList();
    }
}
