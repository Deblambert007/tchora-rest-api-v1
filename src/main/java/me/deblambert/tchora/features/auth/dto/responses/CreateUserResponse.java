package me.deblambert.tchora.features.auth.dto.responses;

import me.deblambert.tchora.features.user.dto.responses.UserResponse;

public record CreateUserResponse(
        String message,
        UserResponse user
) {
}
