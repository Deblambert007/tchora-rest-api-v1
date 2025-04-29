package me.deblambert.tchorarestapiv1.features.profile.repository;

import me.deblambert.tchorarestapiv1.features.profile.entities.ProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfileRepository extends JpaRepository<ProfileEntity, Long> {
}
