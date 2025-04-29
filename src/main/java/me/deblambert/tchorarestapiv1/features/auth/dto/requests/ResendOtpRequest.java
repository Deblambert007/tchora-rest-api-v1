package me.deblambert.tchorarestapiv1.features.auth.dto.requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ResendOtpRequest(
        @Email(message = "Please provide a valid email address.")
        @NotBlank(message = "Email is required.")
        String email
) {
}
