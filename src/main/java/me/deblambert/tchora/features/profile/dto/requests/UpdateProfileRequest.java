package me.deblambert.tchora.features.profile.dto.requests;

import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;

public record UpdateProfileRequest(
        @Size(min = 2, max = 100, message = "Firstname must be between 2 and 100 characters!")
        String firstName,

        @Size(min = 2, max = 100, message = "Firstname must be between 2 and 100 characters!")
        String lastName,

        @URL(message = "Invalid format URL!")
        String avatarUrl,

        @Size(max = 255, message = "Bio must be less than 255 characters!")
        String bio,

        @Size(min = 8, max = 15, message = "Phone number must be between 8 and 15 characters!")
        String phoneNumber
) {
}
