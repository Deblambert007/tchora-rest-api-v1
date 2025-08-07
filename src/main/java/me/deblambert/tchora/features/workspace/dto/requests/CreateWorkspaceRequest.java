package me.deblambert.tchora.features.workspace.dto.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateWorkspaceRequest(
        @NotBlank(message = "Name is required!")
        String name,

        @Size(max = 100)
        String description
) {
}
