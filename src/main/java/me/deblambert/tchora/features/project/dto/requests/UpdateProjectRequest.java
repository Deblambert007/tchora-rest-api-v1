package me.deblambert.tchora.features.project.dto.requests;

import jakarta.validation.constraints.Size;
import me.deblambert.tchora.features.workspace.entities.WorkspaceEntity;

public record UpdateProjectRequest(
        String name,

        @Size(min = 100)
        String description,

        WorkspaceEntity workspace
) {
}
