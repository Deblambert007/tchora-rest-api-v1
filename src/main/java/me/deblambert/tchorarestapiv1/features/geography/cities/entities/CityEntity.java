package me.deblambert.tchorarestapiv1.features.geography.cities.entities;

import jakarta.persistence.*;
import lombok.Data;
import me.deblambert.tchorarestapiv1.features.geography.country.entities.CountryEntity;

import java.util.UUID;

@Data
@Entity
@Table(name = "cities")
public class CityEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    @Column(nullable = false)
    private String name;

    @ManyToOne
    @JoinColumn(name = "country_id")
    private CountryEntity country;
}
