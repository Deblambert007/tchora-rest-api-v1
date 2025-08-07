package me.deblambert.tchora.features.profile.dto.responses;

import lombok.Builder;

@Builder
public record ProfileResponse(
        Long id,
        String firstName,
        String lastName,
        String avatarUrl,
        String bio,
        String phoneNumber
) {
}
