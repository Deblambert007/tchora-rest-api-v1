package me.deblambert.tchora.features.ticket.dto.requests;

import jakarta.validation.constraints.NotBlank;
import me.deblambert.tchora.features.project.entities.ProjectEntity;
import me.deblambert.tchora.features.ticket.type.PriorityType;
import me.deblambert.tchora.features.ticket.type.StatusType;
import me.deblambert.tchora.features.user.entities.UserEntity;

public record CreateTicketRequest(
        @NotBlank(message = "Title is required!")
        String title,

        @NotBlank(message = "Project is required!")
        ProjectEntity project,

        @NotBlank(message = "Assignee is required!")
        UserEntity assignee,

        @NotBlank(message = "Status is required!")
        StatusType status,

        @NotBlank(message = "Priority is required!")
        PriorityType priority
) {
}
