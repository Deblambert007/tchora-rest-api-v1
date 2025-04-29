package me.deblambert.tchorarestapiv1.features.geography.cities.service;

import lombok.RequiredArgsConstructor;
import me.deblambert.tchorarestapiv1.features.geography.cities.entities.CityEntity;
import me.deblambert.tchorarestapiv1.features.geography.cities.repository.CityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CityService {
    private final CityRepository cityRepository;

    public List<CityEntity> findAll() {
        return cityRepository.findAll();
    }
}
