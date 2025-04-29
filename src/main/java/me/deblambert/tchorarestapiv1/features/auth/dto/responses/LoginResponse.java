package me.deblambert.tchorarestapiv1.features.auth.dto.responses;

public record LoginResponse(
        String message,
        String token
) {
}
