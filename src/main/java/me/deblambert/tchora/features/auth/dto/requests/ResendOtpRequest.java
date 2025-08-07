package me.deblambert.tchora.features.auth.dto.requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ResendOtpRequest(
        @Email(message = "Invalid format Email")
        @NotBlank(message = "Email is required")
        String email
) {
}
