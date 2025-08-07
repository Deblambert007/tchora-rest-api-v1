package me.deblambert.tchora.features.workspace.dto.requests;

import jakarta.validation.constraints.Size;

public record UpdateWorkspaceRequest(
        String name,

        @Size(max = 100)
        String description
) {
}
