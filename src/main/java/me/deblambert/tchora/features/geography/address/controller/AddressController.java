package me.deblambert.tchora.features.geography.address.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import me.deblambert.tchora.features.geography.address.dto.requests.UpdateAddressRequest;
import me.deblambert.tchora.features.geography.address.dto.responses.AddressResponse;
import me.deblambert.tchora.features.geography.address.service.AddressService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/addresses")
@AllArgsConstructor
public class AddressController {
    private final AddressService addressService;

    @PatchMapping
    public ResponseEntity<AddressResponse> updateAddress(
            @RequestParam(required = false) Long countryId,
            @RequestParam(required = false) Long cityId,
            @Valid @RequestBody UpdateAddressRequest request
    ) {
        return ResponseEntity.ok(this.addressService.updateAddress(countryId, cityId, request));
    }

}
