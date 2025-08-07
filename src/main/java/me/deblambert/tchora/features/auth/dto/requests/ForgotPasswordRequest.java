package me.deblambert.tchora.features.auth.dto.requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ForgotPasswordRequest(
        @NotBlank(message = "Email is required!")
        @Email(message = "Invalid format Email!")
        String email
) {
}
