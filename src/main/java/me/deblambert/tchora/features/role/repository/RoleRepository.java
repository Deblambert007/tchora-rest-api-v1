package me.deblambert.tchora.features.role.repository;

import me.deblambert.tchora.features.role.entities.RoleEntity;
import me.deblambert.tchora.features.role.type.RoleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<RoleEntity, Long> {
    Optional<RoleEntity> findByName(RoleType roleType);

    Boolean existsByName(RoleType roleType);
}

