package me.deblambert.tchora.features.workspace.dto.requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record InviteMemberRequest(
        @Email
        @NotBlank(message = "User Email is required")
        String userEmail
) {
}
