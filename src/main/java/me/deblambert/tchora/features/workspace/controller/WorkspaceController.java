package me.deblambert.tchora.features.workspace.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import me.deblambert.tchora.features.workspace.dto.requests.CreateWorkspaceRequest;
import me.deblambert.tchora.features.workspace.dto.requests.InviteMemberRequest;
import me.deblambert.tchora.features.workspace.dto.requests.UpdateWorkspaceRequest;
import me.deblambert.tchora.features.workspace.dto.responses.WorkspaceMemberResponse;
import me.deblambert.tchora.features.workspace.dto.responses.WorkspaceResponse;
import me.deblambert.tchora.features.workspace.service.WorkspaceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/workspaces")
@RequiredArgsConstructor
public class WorkspaceController {
    private final WorkspaceService workspaceService;

    @GetMapping("/{workspaceId}")
    public ResponseEntity<WorkspaceResponse> getWorkspace(@PathVariable Long workspaceId) {
        return ResponseEntity.ok(this.workspaceService.getWorkspace(workspaceId));
    }

    @GetMapping
    public ResponseEntity<List<WorkspaceResponse>> getWorkspaces() {
        return ResponseEntity.ok(this.workspaceService.getWorkspaces());
    }

    @PostMapping
    public ResponseEntity<WorkspaceResponse> createWorkspace(@Valid @RequestBody CreateWorkspaceRequest request) {
        return ResponseEntity.ok(this.workspaceService.createWorkspace(request));
    }

    @PatchMapping("/{workspaceId}")
    public ResponseEntity<WorkspaceResponse> updateWorkspace(@PathVariable Long workspaceId,  @Valid @RequestBody UpdateWorkspaceRequest request) {
        return ResponseEntity.ok(this.workspaceService.updateWorkspace(workspaceId, request));
    }

    @DeleteMapping("/{workspaceId}")
    public ResponseEntity<Void> deleteWorkspace(@PathVariable Long workspaceId) {
        this.workspaceService.deleteWorkspace(workspaceId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{workspaceId}/{roleId}")
    public ResponseEntity<WorkspaceMemberResponse> inviteMember(@PathVariable Long workspaceId, @PathVariable Long roleId, @Valid @RequestBody InviteMemberRequest request) {
        return ResponseEntity.ok(this.workspaceService.inviteMemberByWorkspaceId(workspaceId, roleId, request));
    }


}
