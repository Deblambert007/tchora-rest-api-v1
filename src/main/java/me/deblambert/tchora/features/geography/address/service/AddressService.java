package me.deblambert.tchora.features.geography.address.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import me.deblambert.tchora.common.utils.auth.AuthUtils;
import me.deblambert.tchora.features.geography.address.dto.requests.UpdateAddressRequest;
import me.deblambert.tchora.features.geography.address.dto.responses.AddressResponse;
import me.deblambert.tchora.features.geography.address.entities.AddressEntity;
import me.deblambert.tchora.features.geography.address.mapper.AddressMapper;
import me.deblambert.tchora.features.geography.address.repository.AddressRepository;
import me.deblambert.tchora.features.geography.city.entities.CityEntity;
import me.deblambert.tchora.features.geography.city.repository.CityRepository;
import me.deblambert.tchora.features.geography.country.entities.CountryEntity;
import me.deblambert.tchora.features.geography.country.repository.CountryRepository;
import me.deblambert.tchora.features.user.entities.UserEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AddressService {
    private final AddressRepository addressRepository;
    private final CityRepository cityRepository;
    private final CountryRepository countryRepository;
    private final AuthUtils authUtils;
    private final AddressMapper addressMapper;

    public AddressResponse updateAddress(Long countryId, Long cityId, UpdateAddressRequest request) {
        UserEntity user = authUtils.getCurrentUser();
        AddressEntity address = user.getProfile().getAddress();

        if (request.street() != null) {
            address.setStreet(request.street());
        }

        if (request.postalCode() != null) {
            address.setPostalCode(request.postalCode());
        }

        if (countryId != null) {
            CountryEntity country = countryRepository.findById(countryId)
                    .orElseThrow(() -> new EntityNotFoundException("Country not found with id: " + countryId));
            address.setCountry(country);
        }

        if (cityId != null) {
            CityEntity city = cityRepository.findById(cityId)
                    .orElseThrow(() -> new EntityNotFoundException("City not found with id: " + cityId));
            address.setCity(city);
        }

        addressRepository.save(address);
        return addressMapper.toDto(address);
    }
}
