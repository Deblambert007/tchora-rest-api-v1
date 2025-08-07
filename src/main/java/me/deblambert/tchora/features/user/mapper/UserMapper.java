package me.deblambert.tchora.features.user.mapper;

import me.deblambert.tchora.features.profile.dto.responses.ProfileResponse;
import me.deblambert.tchora.features.profile.entities.ProfileEntity;
import me.deblambert.tchora.features.role.dto.responses.RoleResponse;
import me.deblambert.tchora.features.user.dto.responses.UserResponse;
import me.deblambert.tchora.features.user.entities.UserEntity;
import me.deblambert.tchora.features.workspace.dto.responses.WorkspaceResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserMapper {

    public UserResponse toDto(UserEntity entity) {
        ProfileEntity profile = entity.getProfile();


        List<RoleResponse> roles = entity.getRoles().stream()
                .map(role -> new RoleResponse(role.getId(), role.getName(), role.getDescription()))
                .toList();

        List<WorkspaceResponse> workspaces = entity.getWorkspaces().stream()
                .map(workspace -> new WorkspaceResponse(workspace.getId(), workspace.getName(), workspace.getDescription()))
                .toList();

        ProfileResponse profileResponse = new ProfileResponse(profile.getId(), profile.getFirstName(), profile.getLastName(), profile.getAvatarUrl(), profile.getBio(), profile.getPhoneNumber());


        return UserResponse.builder()
                .id(entity.getId())
                .profile(profileResponse)
                .email(entity.getEmail())
                .username(entity.getUsername())
                .roles(roles)
                .workspaces(workspaces)
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

}
