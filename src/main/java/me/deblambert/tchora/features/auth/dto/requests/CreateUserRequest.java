package me.deblambert.tchora.features.auth.dto.requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(
        @NotBlank(message = "Firstname is required!")
        String firstName,

        @NotBlank(message = "Lastname is required!")
        String lastName,

        @Email(message = "Invalid format Email!")
        @NotBlank(message = "Email is required!")
        String email,

        @NotBlank(message = "Username is required!")
        String username,

        @Size(min = 8)
        @NotBlank(message = "Password is required!")
        String password
) {
}
