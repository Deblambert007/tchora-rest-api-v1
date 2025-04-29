package me.deblambert.tchorarestapiv1.features.project.entities;

import jakarta.persistence.*;
import lombok.Data;
import me.deblambert.tchorarestapiv1.features.ticket.entities.TicketEntity;
import me.deblambert.tchorarestapiv1.features.workspace.entities.WorkspaceEntity;

import java.util.List;
import java.util.UUID;

@Data
@Entity
@Table(name = "projects")
public class ProjectEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column
    private String description;

    @ManyToOne
    @JoinColumn(name = "workspace_id")
    private WorkspaceEntity workspace;

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL)
    private List<TicketEntity> tickets;

}
