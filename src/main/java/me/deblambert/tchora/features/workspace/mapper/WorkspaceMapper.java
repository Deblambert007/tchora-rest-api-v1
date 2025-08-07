package me.deblambert.tchora.features.workspace.mapper;

import me.deblambert.tchora.features.workspace.dto.responses.WorkspaceResponse;
import me.deblambert.tchora.features.workspace.entities.WorkspaceEntity;
import org.springframework.stereotype.Component;

@Component
public class WorkspaceMapper {

    public WorkspaceResponse toDto(WorkspaceEntity entity) {
        return WorkspaceResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .build();
    }

}
