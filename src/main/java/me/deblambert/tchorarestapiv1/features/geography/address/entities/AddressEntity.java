package me.deblambert.tchorarestapiv1.features.geography.address.entities;

import jakarta.persistence.*;
import lombok.Data;
import me.deblambert.tchorarestapiv1.features.geography.cities.entities.CityEntity;
import me.deblambert.tchorarestapiv1.features.geography.country.entities.CountryEntity;

import java.util.UUID;

@Data
@Entity
@Table(name = "Addresses")
public class AddressEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    @Column(nullable = false)
    private String street;

    @Column
    private String postalCode;

    @ManyToOne
    @JoinColumn(name = "country_id", nullable = false)
    private CountryEntity country;

    @ManyToOne
    @JoinColumn(name = "city_id", nullable = false)
    private CityEntity city;
}
