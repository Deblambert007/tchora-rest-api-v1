package me.deblambert.tchorarestapiv1.features.geography.cli;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import me.deblambert.tchorarestapiv1.features.geography.cities.entities.CityEntity;
import me.deblambert.tchorarestapiv1.features.geography.cities.repository.CityRepository;
import me.deblambert.tchorarestapiv1.features.geography.country.entities.CountryEntity;
import me.deblambert.tchorarestapiv1.features.geography.country.repository.CountryRepository;
import me.deblambert.tchorarestapiv1.features.geography.dto.CountryAndCityDto;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
@RequiredArgsConstructor
public class GeographyCommandLineRunner implements CommandLineRunner {
    private final CountryRepository countryRepository;
    private final CityRepository cityRepository;
    private final ObjectMapper objectMapper;


    @Override
    public void run(String... args) throws Exception {
        File file = new File("src/main/resources/geography-data.json");

        CountryAndCityDto[] entries = objectMapper.readValue(file, CountryAndCityDto[].class);

        for (CountryAndCityDto entry : entries) {
            CountryEntity countryEntity = this.countryRepository.findByName(entry.name())
                    .orElseGet(() -> {
                        CountryEntity country = new CountryEntity();
                        country.setName(entry.name());
                        return countryRepository.save(country);
                    });

            for (String cityName : entry.cities()) {
                boolean cityExists = this.cityRepository.findByNameAndCountry(cityName, countryEntity).isPresent();
                if (cityExists) continue;

                CityEntity cityEntity = new CityEntity();
                cityEntity.setName(cityName);
                cityEntity.setCountry(countryEntity);
                cityRepository.save(cityEntity);
            }
        }
    }
}
