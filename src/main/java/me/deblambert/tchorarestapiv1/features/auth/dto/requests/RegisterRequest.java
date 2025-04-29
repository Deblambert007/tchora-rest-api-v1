package me.deblambert.tchorarestapiv1.features.auth.dto.requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.Length;

import java.util.UUID;

public record RegisterRequest(
        @Size(min = 2, max = 30)
        @NotBlank(message = "Firstname is required.")
        String firstName,

        @Size(min = 2, max = 30)
        @NotBlank(message = "Lastname is required.")
        String lastName,

        @Size(min = 5, max = 20)
        @NotBlank(message = "Username is required.")
        String username,

        @Email(message = "Invalid email format.")
        @NotBlank(message = "Email is required.")
        String email,

        @NotBlank(message = "Password is required.")
        String password,

        @NotBlank(message = "Street is required.")
        String street,

        @Length(min = 4)
        String codePostal,

        @NotNull(message = "Country is required.")
        UUID countryId,

        @NotNull(message = "City is required.")
        UUID cityId
) {
}
