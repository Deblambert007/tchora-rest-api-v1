package me.deblambert.tchora.features.workspace.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import me.deblambert.tchora.common.exceptions.errors.entities.EntityAlreadyExistsException;
import me.deblambert.tchora.common.utils.auth.AuthUtils;
import me.deblambert.tchora.features.role.entities.RoleEntity;
import me.deblambert.tchora.features.role.repository.RoleRepository;
import me.deblambert.tchora.features.role.type.PermissionType;
import me.deblambert.tchora.features.role.type.RoleType;
import me.deblambert.tchora.features.user.repository.UserRepository;
import me.deblambert.tchora.features.workspace.dto.requests.CreateWorkspaceRequest;
import me.deblambert.tchora.features.workspace.dto.requests.InviteMemberRequest;
import me.deblambert.tchora.features.workspace.dto.requests.UpdateWorkspaceRequest;
import me.deblambert.tchora.features.workspace.dto.responses.WorkspaceMemberResponse;
import me.deblambert.tchora.features.workspace.dto.responses.WorkspaceResponse;
import me.deblambert.tchora.features.workspace.entities.WorkspaceEntity;
import me.deblambert.tchora.features.workspace.entities.WorkspaceMemberEntity;
import me.deblambert.tchora.features.workspace.mapper.WorkspaceMapper;
import me.deblambert.tchora.features.workspace.mapper.WorkspaceMemberMapper;
import me.deblambert.tchora.features.workspace.repositories.WorkspaceMemberRepository;
import me.deblambert.tchora.features.workspace.repositories.WorkspaceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class WorkspaceService {

    private final UserRepository userRepository;
    private final WorkspaceRepository workspaceRepository;
    private final WorkspaceMemberRepository workspaceMemberRepository;
    private final WorkspaceMemberMapper  workspaceMemberMapper;
    private final WorkspaceMapper workspaceMapper;
    private final AuthUtils authUtils;
    private final RoleRepository roleRepository;


    public WorkspaceResponse getWorkspace(Long workspaceId) {
        var currentUser = this.authUtils.getCurrentUser();

        WorkspaceEntity workspace = currentUser.getWorkspaces().stream()
                .filter(ws -> ws.getId().equals(workspaceId))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Workspace does not exist."));

        return this.workspaceMapper.toDto(workspace);
    }


    public List<WorkspaceResponse> getWorkspaces() {
        var currentUser = this.authUtils.getCurrentUser();

        List<WorkspaceEntity> workspaces = this.workspaceRepository.findByOwner(currentUser);

        return workspaces.stream()
                .map(workspaceMapper::toDto)
                .toList();
    }


    public WorkspaceResponse createWorkspace(CreateWorkspaceRequest request) {
        var currentUser = this.authUtils.getCurrentUser();

        boolean exists = this.workspaceRepository.existsByNameAndOwner(request.name(), currentUser);
        if (exists) {
            throw new EntityAlreadyExistsException("A workspace with this name already exists for this user.");
        }

        var workspace = new WorkspaceEntity();
        workspace.setName(request.name());
        workspace.setDescription(request.description());
        workspace.setOwner(currentUser);

        var savedWorkspace = this.workspaceRepository.save(workspace);
        return this.workspaceMapper.toDto(savedWorkspace);
    }

    public WorkspaceResponse updateWorkspace(Long workspaceId, UpdateWorkspaceRequest request) {
        var currentUser = this.authUtils.getCurrentUser();

        List<WorkspaceEntity> workspaces = this.workspaceRepository.findByOwner(currentUser);

        var workspace = workspaces.stream()
                .filter(ws -> ws.getId().equals(workspaceId))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Workspace does not exist."));

        if (workspaces.getFirst().getId().equals(workspaceId)) {
            throw new IllegalStateException("You cannot modify your default workspace.");
        }

        if (request.name() != null && !request.name().isBlank()) {
            workspace.setName(request.name().trim());
        }

        if (request.description() != null && !request.description().isBlank()) {
            workspace.setDescription(request.description().trim());
        }

        WorkspaceEntity updatedWorkspace = this.workspaceRepository.save(workspace);
        return this.workspaceMapper.toDto(updatedWorkspace);
    }

    @Transactional
    public void deleteWorkspace(Long workspaceId) {
        var currentUser = this.authUtils.getCurrentUser();

        List<WorkspaceEntity> workspaces = this.workspaceRepository.findByOwner(currentUser);

        var workspace = workspaces.stream()
                .filter(ws -> ws.getId().equals(workspaceId))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Workspace does not exist."));

        if (workspaces.getFirst().getId().equals(workspaceId)) {
            throw new IllegalStateException("You cannot delete your default workspace.");
        }

        this.workspaceRepository.delete(workspace);
    }

    public WorkspaceMemberResponse inviteMemberByWorkspaceId(Long workspaceId, Long roleId, InviteMemberRequest request) {
        var currentUser = this.authUtils.getCurrentUser();

        var workspace = currentUser.getWorkspaces().stream()
                .filter(ws -> ws.getId().equals(workspaceId))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Workspace does not exist."));

        var invitedMember = this.userRepository.findByEmail(request.userEmail())
                .orElseThrow(() -> new EntityNotFoundException("User does not exist."));

        var role = this.roleRepository.findById(roleId)
                .orElseThrow(() -> new EntityNotFoundException("Role does not exist."));

        var newRole = getNewRole(role);

        var savedRole = this.roleRepository.save(newRole);

        var workspaceMember = new WorkspaceMemberEntity();
        workspaceMember.setWorkspace(workspace);
        workspaceMember.setMember(invitedMember);
        workspaceMember.setRole(savedRole);

        var savedWorkspaceMember = this.workspaceMemberRepository.save(workspaceMember);
        return this.workspaceMemberMapper.toDto(savedWorkspaceMember);
    }

    private static RoleEntity getNewRole(RoleEntity role) {
        var newRole = new RoleEntity();

        if (role.getName().name().equals(RoleType.MEMBER.name())) {
            newRole.setName(RoleType.MEMBER);
            newRole.setDescription("ROLE_"+RoleType.MEMBER.name().toUpperCase());
            newRole.setPermissions(Set.of(
                    PermissionType.READ
            ));
        }

        if (role.getName().name().equals(RoleType.GUEST.name())) {
            newRole.setName(RoleType.GUEST);
            newRole.setDescription("ROLE_"+RoleType.MEMBER.name().toUpperCase());
            newRole.setPermissions(Set.of(
                    PermissionType.READ
            ));
        }
        return newRole;
    }
}
