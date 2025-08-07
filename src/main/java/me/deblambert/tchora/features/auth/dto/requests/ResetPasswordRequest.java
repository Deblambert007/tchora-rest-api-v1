package me.deblambert.tchora.features.auth.dto.requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ResetPasswordRequest(
        @NotBlank(message = "Email is required!")
        @Email(message = "Invalid format Email!")
        String email,

        @NotNull(message = "OTP is required!")
        int otp,

        @Size(min = 8)
        @NotBlank(message = "New Password is required:")
        String newPassword
) {
}
