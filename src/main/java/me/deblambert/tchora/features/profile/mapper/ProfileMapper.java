package me.deblambert.tchora.features.profile.mapper;

import me.deblambert.tchora.features.profile.dto.responses.ProfileResponse;
import me.deblambert.tchora.features.profile.entities.ProfileEntity;
import org.springframework.stereotype.Component;

@Component
public class ProfileMapper {
    public ProfileResponse toDto(ProfileEntity profile) {
        if (profile == null) {
            return null;
        }

        return ProfileResponse.builder()
                .id(profile.getId())
                .firstName(profile.getFirstName())
                .lastName(profile.getLastName())
                .avatarUrl(profile.getAvatarUrl())
                .bio(profile.getBio())
                .phoneNumber(profile.getPhoneNumber())
                .build();
    }
}
