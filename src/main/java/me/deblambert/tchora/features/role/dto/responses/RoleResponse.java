package me.deblambert.tchora.features.role.dto.responses;

import lombok.Builder;
import me.deblambert.tchora.features.role.type.PermissionType;
import me.deblambert.tchora.features.role.type.RoleType;

import java.util.List;

@Builder
public record RoleResponse(
        Long id,
        RoleType name,
        String description
) {
}
