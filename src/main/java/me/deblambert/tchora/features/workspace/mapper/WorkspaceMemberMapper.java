package me.deblambert.tchora.features.workspace.mapper;

import lombok.AllArgsConstructor;
import me.deblambert.tchora.features.role.mapper.RoleMapper;
import me.deblambert.tchora.features.workspace.dto.responses.WorkspaceMemberResponse;
import me.deblambert.tchora.features.workspace.dto.responses.WorkspaceResponse;
import me.deblambert.tchora.features.workspace.entities.WorkspaceMemberEntity;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class WorkspaceMemberMapper {
    private WorkspaceMapper workspaceMapper;
    private RoleMapper roleMapper;

    public WorkspaceMemberResponse toDto(WorkspaceMemberEntity entity) {
        var workspace = this.workspaceMapper.toDto(entity.getWorkspace());
        var role = this.roleMapper.toDto(entity.getRole());
        var member = entity.getMember();

        return WorkspaceMemberResponse.builder()
                .id(entity.getId())
                .userId(member.getId())
                .userEmail(member.getEmail())
                .role(role)
//                .status(status)
                .workspace(workspace)
                .build();
    }
}
