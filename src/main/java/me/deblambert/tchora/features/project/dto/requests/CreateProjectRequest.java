package me.deblambert.tchora.features.project.dto.requests;

import jakarta.validation.constraints.NotBlank;
import me.deblambert.tchora.features.workspace.entities.WorkspaceEntity;

public record CreateProjectRequest(
        @NotBlank(message = "Name is required!")
        String name,

        @NotBlank(message = "Description is required!")
        String description,

        @NotBlank(message = "Workspace is required!")
        WorkspaceEntity workspace
) {
}
