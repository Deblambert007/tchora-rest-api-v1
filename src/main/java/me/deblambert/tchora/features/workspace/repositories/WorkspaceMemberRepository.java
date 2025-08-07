package me.deblambert.tchora.features.workspace.repositories;

import me.deblambert.tchora.features.workspace.entities.WorkspaceMemberEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkspaceMemberRepository extends JpaRepository<WorkspaceMemberEntity, Long> {
}
