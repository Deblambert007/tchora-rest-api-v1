package me.deblambert.tchorarestapiv1.features.team.entities;

import jakarta.persistence.*;
import lombok.Data;
import me.deblambert.tchorarestapiv1.features.user.entities.UserEntity;
import me.deblambert.tchorarestapiv1.features.workspace.entities.WorkspaceEntity;

import java.util.Set;
import java.util.UUID;

@Data
@Entity
@Table(name = "teams")
public class TeamEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    @Column(nullable = false, unique = true)
    public String name;

    @Column
    public String description;

    @ManyToOne
    @JoinColumn(name = "workspace_id")
    private WorkspaceEntity workspace;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "team_members",
            joinColumns = @JoinColumn(name = "team"),
            inverseJoinColumns = @JoinColumn(name = "member")
    )
    private Set<UserEntity> members;

}
