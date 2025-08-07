package me.deblambert.tchora.features.role.service;

import lombok.RequiredArgsConstructor;
import me.deblambert.tchora.features.role.dto.responses.RoleResponse;
import me.deblambert.tchora.features.role.mapper.RoleMapper;
import me.deblambert.tchora.features.role.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleService {
    private RoleRepository roleRepository;
    private RoleMapper roleMapper;

    public List<RoleResponse> getRoles() {
        var roles = this.roleRepository.findAll();
        return roles.stream()
                .map(roleMapper::toDto)
                .toList();
    }
}
