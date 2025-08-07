package me.deblambert.tchora.features.auth.dto.responses;

public record ConnectUserResponse(
        String message,
        String token
) {
}
