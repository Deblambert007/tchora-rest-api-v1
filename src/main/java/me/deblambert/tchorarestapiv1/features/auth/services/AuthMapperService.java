package me.deblambert.tchorarestapiv1.features.auth.services;

import me.deblambert.tchorarestapiv1.features.auth.dto.mapper.RegisterMapper;
import me.deblambert.tchorarestapiv1.features.auth.dto.responses.RegisterResponse;
import me.deblambert.tchorarestapiv1.features.auth.dto.responses.RegisterRoleResponse;
import me.deblambert.tchorarestapiv1.features.auth.dto.responses.RegisterWorkspaceResponse;
import me.deblambert.tchorarestapiv1.features.geography.address.entities.AddressEntity;
import me.deblambert.tchorarestapiv1.features.profile.entities.ProfileEntity;
import me.deblambert.tchorarestapiv1.features.user.entities.UserEntity;
import org.springframework.stereotype.Service;

@Service
public class AuthMapperService implements RegisterMapper {

    @Override
    public RegisterResponse toDto(UserEntity userEntity) {
        ProfileEntity profile = userEntity.getProfile();
        AddressEntity address = profile != null ? profile.getAddress() : null;

        RegisterRoleResponse role = userEntity.getRoles().stream()
                .findFirst()
                .map(r -> new RegisterRoleResponse(r.getName().name(), r.getDescription()))
                .orElse(null);

        RegisterWorkspaceResponse workspace = userEntity.getWorkspaces().stream()
                .findFirst()
                .map(ws -> new RegisterWorkspaceResponse(ws.getName(), ws.getDescription()))
                .orElse(null);

        return new RegisterResponse(
                userEntity.getId(),
                profile != null ? profile.getFirstName() : null,
                profile != null ? profile.getLastName() : null,
                profile != null ? profile.getAvatarUrl() : null,
                profile != null ? profile.getBio() : null,
                profile != null ? profile.getPhoneNumber() : null,
                userEntity.getUsername(),
                userEntity.getEmail(),
                address != null ? address.getStreet() : null,
                address != null ? address.getPostalCode() : null,
                address != null ? address.getCountry().getName() : null,
                address != null ? address.getCity().getName() : null,
                role,
                workspace
        );

    }
}
