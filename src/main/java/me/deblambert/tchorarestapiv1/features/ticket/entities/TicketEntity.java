package me.deblambert.tchorarestapiv1.features.ticket.entities;

import jakarta.persistence.*;
import lombok.Data;
import me.deblambert.tchorarestapiv1.features.project.entities.ProjectEntity;
import me.deblambert.tchorarestapiv1.features.ticket.types.PriorityType;
import me.deblambert.tchorarestapiv1.features.ticket.types.StatusType;
import me.deblambert.tchorarestapiv1.features.user.entities.UserEntity;

import java.util.UUID;

@Data
@Entity
@Table(name = "tickets")
public class TicketEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    @Column(nullable = false, unique = true)
    private String title;

    @Column
    private String description;

    @ManyToOne
    @JoinColumn(name = "project_id", nullable = false)
    private ProjectEntity project;

    @ManyToOne
    @JoinColumn(name = "assignee_id", nullable = false)
    private UserEntity assignee;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private StatusType status;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private PriorityType priority;
}
