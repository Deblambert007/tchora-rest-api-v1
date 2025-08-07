package me.deblambert.tchora.features.user.dto.responses;

import lombok.Builder;
import me.deblambert.tchora.features.profile.dto.responses.ProfileResponse;
import me.deblambert.tchora.features.role.dto.responses.RoleResponse;
import me.deblambert.tchora.features.workspace.dto.responses.WorkspaceResponse;

import java.time.LocalDateTime;
import java.util.List;

@Builder
public record UserResponse(
        Long id,
        ProfileResponse profile,
        String email,
        String username,
        List<RoleResponse> roles,
        List<WorkspaceResponse> workspaces,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
