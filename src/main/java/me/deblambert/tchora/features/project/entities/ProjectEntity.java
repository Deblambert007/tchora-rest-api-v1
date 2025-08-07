package me.deblambert.tchora.features.project.entities;

import jakarta.persistence.*;
import lombok.*;
import me.deblambert.tchora.features.ticket.entities.TicketEntity;
import me.deblambert.tchora.features.workspace.entities.WorkspaceEntity;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;


@Getter
@Setter
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(
        name = "projects",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"workspace_id", "name"})
        }
)
public class ProjectEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Long id;

    @Column(nullable = false)
    private String name;

    @Column
    private String description;

    @ManyToOne
    @JoinColumn(name = "workspace_id")
    private WorkspaceEntity workspace;

    @OneToMany(mappedBy = "project")
    private List<TicketEntity> tickets;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column
    private LocalDateTime updatedAt;
}
