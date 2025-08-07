package me.deblambert.tchora.features.ticket.mapper;

import me.deblambert.tchora.features.ticket.dto.responses.TicketResponse;
import me.deblambert.tchora.features.ticket.entities.TicketEntity;
import me.deblambert.tchora.features.user.entities.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class TicketMapper {

    TicketResponse toDto(TicketEntity entity) {
        UserEntity assignee = entity.getAssignee();
        String email = assignee != null ? assignee.getEmail() : null;

        return TicketResponse.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .description(entity.getDescription())
                .project(entity.getProject().getName())
                .assignee(email)
                .status(entity.getStatus().name())
                .priority(entity.getPriority().name())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
