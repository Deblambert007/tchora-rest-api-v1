package me.deblambert.tchora.features.geography.address.dto.responses;

import lombok.Builder;

@Builder
public record AddressResponse(
        Long id,
        String street,
        String postalCode,
        String country,
        String city
) {
}
