package me.deblambert.tchorarestapiv1.features.profile.entities;

import jakarta.persistence.*;
import lombok.Data;
import me.deblambert.tchorarestapiv1.features.geography.address.entities.AddressEntity;

import java.util.UUID;

@Data
@Entity
@Table(name = "profiles")
public class ProfileEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column
    private String avatarUrl;

    @Column
    private String bio;

    @Column
    private String phoneNumber;

    @ManyToOne
    @JoinColumn(name = "address_id")
    private AddressEntity address;
}
