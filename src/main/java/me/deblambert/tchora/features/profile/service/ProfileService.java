package me.deblambert.tchora.features.profile.service;

import lombok.AllArgsConstructor;
import me.deblambert.tchora.common.utils.auth.AuthUtils;
import me.deblambert.tchora.features.profile.dto.requests.UpdateProfileRequest;
import me.deblambert.tchora.features.profile.dto.responses.ProfileResponse;
import me.deblambert.tchora.features.profile.entities.ProfileEntity;
import me.deblambert.tchora.features.profile.mapper.ProfileMapper;
import me.deblambert.tchora.features.profile.repository.ProfileRepository;
import me.deblambert.tchora.features.user.entities.UserEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ProfileService {
    private final AuthUtils authUtils;
    private final ProfileMapper profileMapper;
    private final ProfileRepository profileRepository;

    public ProfileResponse getProfile() {
        UserEntity currentUser = this.authUtils.getCurrentUser();
        ProfileEntity profile = currentUser.getProfile();

        return this.profileMapper.toDto(profile);
    }

    public ProfileResponse updateProfile(UpdateProfileRequest request) {
        UserEntity currentUser = this.authUtils.getCurrentUser();
        ProfileEntity profile = currentUser.getProfile();

        if (request.firstName() != null) profile.setFirstName(request.firstName());
        if (request.lastName() != null) profile.setLastName(request.lastName());
        if (request.avatarUrl() != null) profile.setAvatarUrl(request.avatarUrl());
        if (request.bio() != null) profile.setBio(request.bio());
        if (request.phoneNumber() != null) profile.setPhoneNumber(request.phoneNumber());

        this.profileRepository.save(profile);

        return this.profileMapper.toDto(profile);
    }
}

