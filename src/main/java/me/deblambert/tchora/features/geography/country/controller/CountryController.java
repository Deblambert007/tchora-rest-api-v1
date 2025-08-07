package me.deblambert.tchora.features.geography.country.controller;

import lombok.AllArgsConstructor;
import me.deblambert.tchora.features.geography.country.dto.responses.CountryResponse;
import me.deblambert.tchora.features.geography.country.service.CountryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/countries")
@AllArgsConstructor
public class CountryController {
    private final CountryService countryService;

    @GetMapping
    ResponseEntity<List<CountryResponse>> getAllCountries() {
        return ResponseEntity.ok(this.countryService.getAllCountries());
    }
}
