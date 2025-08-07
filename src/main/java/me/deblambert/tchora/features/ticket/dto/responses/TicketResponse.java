package me.deblambert.tchora.features.ticket.dto.responses;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record TicketResponse(
        Long id,
        String title,
        String description,
        String project,
        String assignee,
        String status,
        String priority,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
