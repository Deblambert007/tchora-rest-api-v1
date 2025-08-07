package me.deblambert.tchora.features.project.mapper;

import me.deblambert.tchora.features.project.dto.responses.ProjectResponse;
import me.deblambert.tchora.features.project.entities.ProjectEntity;
import me.deblambert.tchora.features.ticket.dto.responses.TicketResponse;
import me.deblambert.tchora.features.ticket.entities.TicketEntity;
import me.deblambert.tchora.features.user.entities.UserEntity;
import me.deblambert.tchora.features.workspace.dto.responses.WorkspaceResponse;
import me.deblambert.tchora.features.workspace.entities.WorkspaceEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Component
public class ProjectMapper {

    public ProjectResponse toDto(ProjectEntity entity) {
        WorkspaceEntity workspace = entity.getWorkspace();
        WorkspaceResponse workspaceResponse = null;
        List<TicketResponse> ticketResponses = getTicketResponses(entity);


        if (workspace != null) {
            workspaceResponse = new WorkspaceResponse(
                    workspace.getId(),
                    workspace.getName(),
                    workspace.getDescription()
            );
        }

        return ProjectResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .workspace(workspaceResponse)
                .tickets(ticketResponses)
                .build();
    }

    private static List<TicketResponse> getTicketResponses(ProjectEntity entity) {
        List<TicketResponse> ticketResponses = new ArrayList<>();
        if (entity.getTickets() != null) {
            for (TicketEntity ticketEntity : entity.getTickets()) {
                ProjectEntity project = ticketEntity.getProject();
                UserEntity assignee = ticketEntity.getAssignee();

                TicketResponse ticketResponse = new TicketResponse(
                        ticketEntity.getId(),
                        ticketEntity.getTitle(),
                        ticketEntity.getDescription(),
                        project.getName(),
                        assignee.getEmail(),
                        ticketEntity.getStatus().name(),
                        ticketEntity.getPriority().name(),
                        ticketEntity.getCreatedAt(),
                        ticketEntity.getUpdatedAt()
                );
                ticketResponses.add(ticketResponse);
            }
        }
        return ticketResponses;
    }
}


