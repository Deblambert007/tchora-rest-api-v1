package me.deblambert.tchorarestapiv1.features.geography.country.service;

import lombok.RequiredArgsConstructor;
import me.deblambert.tchorarestapiv1.features.geography.country.entities.CountryEntity;
import me.deblambert.tchorarestapiv1.features.geography.country.repository.CountryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CountryService {
    private final CountryRepository countryRepository;

    public List<CountryEntity> findAll() {
        return countryRepository.findAll();
    }

    public CountryEntity findById(UUID id) {
        return countryRepository.findById(id).orElse(null);
    }

    public CountryEntity findByName(String name) {
        return countryRepository.findByName(name).orElse(null);
    }
}
