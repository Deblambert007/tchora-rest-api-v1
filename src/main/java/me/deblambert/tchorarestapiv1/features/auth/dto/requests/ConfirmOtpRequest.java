package me.deblambert.tchorarestapiv1.features.auth.dto.requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ConfirmOtpRequest(
        @Email(message = "Please provide a valid email address.")
        @NotBlank(message = "Email is required.")
        String email,
        @NotNull(message = "Please enter the OTP sent to your email.")
        Integer otp) {

}
