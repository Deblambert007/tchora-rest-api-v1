package me.deblambert.tchorarestapiv1.common.utils.auth;

import me.deblambert.tchorarestapiv1.features.user.entities.UserEntity;
import me.deblambert.tchorarestapiv1.security.auth.entity.CustomUserDetails;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class AuthUtils {
    public static UserEntity getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new UsernameNotFoundException("No authenticated user found. Please log in.");
        }

        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();

        if (customUserDetails == null) {
            throw new UsernameNotFoundException("Authenticated user details are not available.");
        }

        return customUserDetails.user();
    }
}
