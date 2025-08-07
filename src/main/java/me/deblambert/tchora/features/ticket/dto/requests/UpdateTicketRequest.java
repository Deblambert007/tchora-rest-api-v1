package me.deblambert.tchora.features.ticket.dto.requests;

import jakarta.validation.constraints.Size;
import me.deblambert.tchora.features.project.entities.ProjectEntity;
import me.deblambert.tchora.features.ticket.type.PriorityType;
import me.deblambert.tchora.features.ticket.type.StatusType;
import me.deblambert.tchora.features.user.entities.UserEntity;

public record UpdateTicketRequest(
        @Size(min = 100)
        String title,

        @Size(min = 100)
        String description,

        ProjectEntity project,
        UserEntity assignee,
        StatusType status,
        PriorityType priority
) {
}
