package me.deblambert.tchora.common.utils.auth;

import lombok.RequiredArgsConstructor;
import me.deblambert.tchora.features.user.entities.UserEntity;
import me.deblambert.tchora.features.user.mapper.UserMapper;
import me.deblambert.tchora.config.security.auth.entities.CustomUserDetail;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuthUtils {
    private final UserMapper userMapper;

    public UserEntity getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {
            throw new UsernameNotFoundException("No authenticated user found.");
        }

        Object principal = authentication.getPrincipal();

        if (!(principal instanceof CustomUserDetail(UserEntity user))) {
            throw new UsernameNotFoundException("Invalid user principal.");
        }

        return user;
    }

}
