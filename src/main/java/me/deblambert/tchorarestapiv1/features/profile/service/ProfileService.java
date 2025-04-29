package me.deblambert.tchorarestapiv1.features.profile.service;

import lombok.RequiredArgsConstructor;
import me.deblambert.tchorarestapiv1.features.profile.entities.ProfileEntity;
import me.deblambert.tchorarestapiv1.features.user.entities.UserEntity;
import me.deblambert.tchorarestapiv1.features.user.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfileService {
    private final UserRepository userRepository;

    public ProfileEntity getCurrentUserProfile() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();

        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        if (user.getProfile() == null) {
            throw new UsernameNotFoundException("Profile not found for user");
        }

       return  user.getProfile();
    }


}
