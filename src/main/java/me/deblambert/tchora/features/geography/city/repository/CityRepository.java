package me.deblambert.tchora.features.geography.city.repository;

import me.deblambert.tchora.features.geography.city.entities.CityEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CityRepository extends JpaRepository<CityEntity, Long> {
    Optional<CityEntity> findByNameAndCountryId(String name, Long country);

    List<CityEntity> findAllByCountryId(Long countryId);

}

