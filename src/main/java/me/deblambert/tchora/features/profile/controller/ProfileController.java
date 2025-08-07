package me.deblambert.tchora.features.profile.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import me.deblambert.tchora.features.profile.dto.requests.UpdateProfileRequest;
import me.deblambert.tchora.features.profile.dto.responses.ProfileResponse;
import me.deblambert.tchora.features.profile.service.ProfileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/profiles")
public class ProfileController {
    private final ProfileService profileService;

    @GetMapping
    public ResponseEntity<ProfileResponse> getProfile() {
        ProfileResponse response = this.profileService.getProfile();
        return ResponseEntity.ok(response);
    }

    @PatchMapping
    public ResponseEntity<ProfileResponse> updateProfile(@Valid @RequestBody UpdateProfileRequest request) {
        ProfileResponse response = this.profileService.updateProfile(request);
        return ResponseEntity.ok(response);
    }
}
