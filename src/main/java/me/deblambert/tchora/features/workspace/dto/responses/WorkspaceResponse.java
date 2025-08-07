package me.deblambert.tchora.features.workspace.dto.responses;

import lombok.Builder;
import me.deblambert.tchora.features.project.dto.responses.ProjectResponse;

import java.util.List;

@Builder
public record WorkspaceResponse(
        Long id,
        String name,
        String description
) {
}
