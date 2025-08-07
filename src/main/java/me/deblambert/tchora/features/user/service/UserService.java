package me.deblambert.tchora.features.user.service;

import lombok.AllArgsConstructor;
import me.deblambert.tchora.common.utils.auth.AuthUtils;
import me.deblambert.tchora.features.user.dto.responses.UserResponse;
import me.deblambert.tchora.features.user.mapper.UserMapper;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {
    private final AuthUtils authUtils;
    private final UserMapper userMapper;

    public UserResponse getCurrentUser() {
        var user = this.authUtils.getCurrentUser();
        return this.userMapper.toDto(user);
    }
}
