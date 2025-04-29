package me.deblambert.tchorarestapiv1.features.auth.dto.responses;

public record ConfirmOtpResponse(
        String message,
        RegisterResponse userDto
) {
}
