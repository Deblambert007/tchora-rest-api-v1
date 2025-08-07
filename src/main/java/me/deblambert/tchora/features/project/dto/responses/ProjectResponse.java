package me.deblambert.tchora.features.project.dto.responses;

import lombok.Builder;
import me.deblambert.tchora.features.ticket.dto.responses.TicketResponse;
import me.deblambert.tchora.features.workspace.dto.responses.WorkspaceResponse;

import java.util.List;

@Builder
public record ProjectResponse(
        Long id,
        String name,
        String description,
        WorkspaceResponse workspace,
        List<TicketResponse> tickets
) {
}
