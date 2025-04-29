package me.deblambert.tchorarestapiv1.features.workspace.entities;

import jakarta.persistence.*;
import lombok.*;
import me.deblambert.tchorarestapiv1.features.project.entities.ProjectEntity;
import me.deblambert.tchorarestapiv1.features.team.entities.TeamEntity;
import me.deblambert.tchorarestapiv1.features.user.entities.UserEntity;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(
        name = "workspaces",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"owner_id", "name"})
        }
)
public class WorkspaceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    @Column(nullable = false)
    private String name;

    @Column
    private String description;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private UserEntity owner;

    @OneToMany(mappedBy = "workspace", cascade = CascadeType.ALL)
    private List<ProjectEntity> projects;

    @OneToMany(mappedBy = "workspace", cascade = CascadeType.ALL)
    private List<TeamEntity> teams;

}
