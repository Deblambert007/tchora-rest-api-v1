package me.deblambert.tchorarestapiv1.features.auth.dto.responses;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ResetPasswordRequest(
        @Email(message = "Invalid Email format.")
        @NotBlank(message = "Email is required.")
        String email,
        @NotNull(message = "OTP is required.")
        Integer otp,
        @NotBlank(message = "Password is required.")
        String newPassword) {
}
