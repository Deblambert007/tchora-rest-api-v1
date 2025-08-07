package me.deblambert.tchora.features.role.mapper;

import me.deblambert.tchora.features.role.dto.responses.RoleResponse;
import me.deblambert.tchora.features.role.entities.RoleEntity;
import org.springframework.stereotype.Component;

@Component
public class RoleMapper {
    public RoleResponse toDto(RoleEntity entity) {

        return RoleResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .build();
    }
}
