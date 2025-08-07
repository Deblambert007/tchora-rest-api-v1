package me.deblambert.tchora.features.auth.dto.responses;

import me.deblambert.tchora.features.user.dto.responses.UserResponse;

public record ConfirmOtpResponse(
        String message,
        UserResponse userResponse
) {
}
