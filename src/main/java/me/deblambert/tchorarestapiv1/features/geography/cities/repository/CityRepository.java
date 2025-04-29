package me.deblambert.tchorarestapiv1.features.geography.cities.repository;

import me.deblambert.tchorarestapiv1.features.geography.cities.entities.CityEntity;
import me.deblambert.tchorarestapiv1.features.geography.country.entities.CountryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CityRepository extends JpaRepository<CityEntity, UUID> {
    Optional<CityEntity> findByName(String name);

    Optional<CityEntity> findByNameAndCountry(String name, CountryEntity country);
}
