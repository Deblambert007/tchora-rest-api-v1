package me.deblambert.tchorarestapiv1.features.auth.dto.requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ForgotPasswordRequest(
        @Email(message = "Invalid Email format.")
        @NotBlank(message = "Email is required.")
        String email) {
}
