package me.deblambert.tchorarestapiv1.features.geography.cities.controller;

import lombok.RequiredArgsConstructor;
import me.deblambert.tchorarestapiv1.features.geography.cities.entities.CityEntity;
import me.deblambert.tchorarestapiv1.features.geography.cities.service.CityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/cities")
public class CityController {
    private final CityService cityService;

    @GetMapping("/all")
    public ResponseEntity<List<CityEntity>> findAll() {
        return ResponseEntity.ok(cityService.findAll());
    }

    @GetMapping("/welcome")
    public ResponseEntity<?> welcome() {
        return ResponseEntity.ok("Welcome to Tchorarestapiv1");
    }
}
