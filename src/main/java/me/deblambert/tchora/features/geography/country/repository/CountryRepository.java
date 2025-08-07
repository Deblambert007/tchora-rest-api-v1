package me.deblambert.tchora.features.geography.country.repository;

import me.deblambert.tchora.features.geography.country.entities.CountryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CountryRepository extends JpaRepository<CountryEntity, Long> {
    Optional<CountryEntity> findByName(String name);

    Optional<CountryEntity> findByNameIgnoreCase(String countryName);
}
