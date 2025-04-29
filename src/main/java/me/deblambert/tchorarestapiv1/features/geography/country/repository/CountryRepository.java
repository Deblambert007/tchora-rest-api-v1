package me.deblambert.tchorarestapiv1.features.geography.country.repository;

import me.deblambert.tchorarestapiv1.features.geography.country.entities.CountryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CountryRepository extends JpaRepository<CountryEntity, UUID> {
    Optional<CountryEntity> findByName(String name);
}
