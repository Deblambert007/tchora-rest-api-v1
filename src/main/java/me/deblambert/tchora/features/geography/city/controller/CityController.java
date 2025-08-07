package me.deblambert.tchora.features.geography.city.controller;

import lombok.AllArgsConstructor;
import me.deblambert.tchora.features.geography.city.dto.responses.CityResponse;
import me.deblambert.tchora.features.geography.city.service.CityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/cities")
@AllArgsConstructor
public class CityController {
    private final CityService cityService;

    @GetMapping
    public ResponseEntity<List<CityResponse>> getCities() {
        var cities = this.cityService.getCities();
        return ResponseEntity.ok(cities);
    }

    @GetMapping("/{countryId}")
    public ResponseEntity<List<CityResponse>> getCitiesByCountryId(@PathVariable Long countryId) {
        var cities = this.cityService.getCitiesByCountryId(countryId);
        return ResponseEntity.ok(cities);
    }
}
