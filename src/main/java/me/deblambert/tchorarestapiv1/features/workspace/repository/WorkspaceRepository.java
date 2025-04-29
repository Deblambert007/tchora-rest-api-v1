package me.deblambert.tchorarestapiv1.features.workspace.repository;

import me.deblambert.tchorarestapiv1.features.workspace.entities.WorkspaceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkspaceRepository extends JpaRepository<WorkspaceEntity, Long> {
}
