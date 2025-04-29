package me.deblambert.tchorarestapiv1.features.auth.dto.responses;

import java.util.UUID;

public record RegisterResponse(
        UUID id,
        String firstname,
        String lastname,
        String avatarUrl,
        String bio,
        String phoneNumber,
        String username,
        String email,
        String street,
        String codePostal,
        String country,
        String city,
        RegisterRoleResponse role,
        RegisterWorkspaceResponse workspace
) {
}
