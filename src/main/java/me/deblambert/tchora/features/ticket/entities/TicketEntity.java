package me.deblambert.tchora.features.ticket.entities;

import jakarta.persistence.*;
import lombok.*;
import me.deblambert.tchora.features.project.entities.ProjectEntity;
import me.deblambert.tchora.features.ticket.type.PriorityType;
import me.deblambert.tchora.features.ticket.type.StatusType;
import me.deblambert.tchora.features.user.entities.UserEntity;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(
        name = "Tickets",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"assignee_id", "title"})
        }
)
public class TicketEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Long id;

    @Column(nullable = false)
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

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column
    private LocalDateTime updatedAt;

}
