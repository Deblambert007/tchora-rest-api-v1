package me.deblambert.tchora.features.project.repository;

import me.deblambert.tchora.features.project.entities.ProjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<ProjectEntity, Long> {
}
