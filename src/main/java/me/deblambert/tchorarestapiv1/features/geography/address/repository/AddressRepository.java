package me.deblambert.tchorarestapiv1.features.geography.address.repository;

import me.deblambert.tchorarestapiv1.features.geography.address.entities.AddressEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends JpaRepository<AddressEntity, Long> {
}
