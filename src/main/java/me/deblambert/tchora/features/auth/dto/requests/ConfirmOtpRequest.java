package me.deblambert.tchora.features.auth.dto.requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ConfirmOtpRequest(
        @Email(message = "Invalid format Email!")
        @NotBlank(message = "Email is required!")
        String email,

        @NotNull(message = "otp is required!")
        Integer otp
) {
}
