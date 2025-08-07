package me.deblambert.tchora.features.role.cli;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.deblambert.tchora.features.role.entities.RoleEntity;
import me.deblambert.tchora.features.role.repository.RoleRepository;
import me.deblambert.tchora.features.role.type.RoleType;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class RoleCommandLineRunner implements CommandLineRunner {

    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) {
        for (RoleType roleType : RoleType.values()) {
            boolean exists = roleRepository.existsByName(roleType);
            if (!exists) {
                RoleEntity role = new RoleEntity();
                role.setName(roleType);
                role.setDescription("ROLE_" + roleType.name());
                roleRepository.save(role);
                log.info("Seeded role: {}", roleType.name());
            } else {
                log.info("Role already exists: {}", roleType.name());
            }
        }
    }
}
