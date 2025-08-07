package me.deblambert.tchora.features.ticket.repository;

import me.deblambert.tchora.features.ticket.entities.TicketEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<TicketEntity, Long> {
}
