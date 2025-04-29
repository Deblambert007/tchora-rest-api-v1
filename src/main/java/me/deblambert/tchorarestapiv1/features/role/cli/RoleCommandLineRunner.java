package me.deblambert.tchorarestapiv1.features.role.cli;

import lombok.RequiredArgsConstructor;
import me.deblambert.tchorarestapiv1.common.types.RoleType;
import me.deblambert.tchorarestapiv1.features.role.entities.RoleEntity;
import me.deblambert.tchorarestapiv1.features.role.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RoleCommandLineRunner implements CommandLineRunner {
    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) {
        for (RoleType roleType : RoleType.values()) {
            roleRepository.findByName(roleType).orElseGet(() -> {
                RoleEntity role = new RoleEntity();
                role.setName(roleType);
                role.setDescription("ROLE_" + roleType.name());

                return roleRepository.save(role);
            });
        }
    }
}

