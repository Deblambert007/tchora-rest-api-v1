package me.deblambert.tchora.features.workspace.dto.responses;

import lombok.Builder;
import me.deblambert.tchora.features.role.dto.responses.RoleResponse;

@Builder
public record WorkspaceMemberResponse(
        Long id,
        Long userId,
        String userEmail,
        RoleResponse role,
        WorkspaceResponse workspace
) {
}

