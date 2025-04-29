package me.deblambert.tchorarestapiv1.features.geography.country.controller;

import lombok.RequiredArgsConstructor;
import me.deblambert.tchorarestapiv1.features.geography.country.entities.CountryEntity;
import me.deblambert.tchorarestapiv1.features.geography.country.service.CountryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/countries")
public class CountryController {
    private final CountryService countryService;

    @GetMapping("/all")
    public ResponseEntity<List<CountryEntity>> getAll() {
        return ResponseEntity.ok(countryService.findAll());
    }

    @PostMapping("/{id}")
    public ResponseEntity<CountryEntity> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(countryService.findById(id));
    }

    @PostMapping("/{name}")
    public ResponseEntity<CountryEntity> getByName(@PathVariable String name) {
        return ResponseEntity.ok(countryService.findByName(name));
    }
}
