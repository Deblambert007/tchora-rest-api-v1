package me.deblambert.tchora.features.workspace.repositories;

import me.deblambert.tchora.features.user.entities.UserEntity;
import me.deblambert.tchora.features.workspace.entities.WorkspaceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkspaceRepository extends JpaRepository<WorkspaceEntity, Long> {
    boolean existsByNameAndOwner(String name, UserEntity user);
    List<WorkspaceEntity> findByOwner(UserEntity user);
}
