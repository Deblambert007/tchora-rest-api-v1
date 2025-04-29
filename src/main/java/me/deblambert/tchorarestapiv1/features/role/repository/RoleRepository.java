package me.deblambert.tchorarestapiv1.features.role.repository;

import me.deblambert.tchorarestapiv1.common.types.RoleType;
import me.deblambert.tchorarestapiv1.features.role.entities.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<RoleEntity, Long> {
    Optional<RoleEntity> findByName(RoleType name);
}
