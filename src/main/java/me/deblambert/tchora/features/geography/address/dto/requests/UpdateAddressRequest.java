package me.deblambert.tchora.features.geography.address.dto.requests;

import jakarta.validation.constraints.Size;

public record UpdateAddressRequest(
        @Size(max = 100)
        String street,

        @Size(max = 15)
        String postalCode
) {
}
