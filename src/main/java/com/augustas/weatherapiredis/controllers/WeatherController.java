package com.augustas.weatherapiredis.controllers;

import com.augustas.weatherapiredis.services.WeatherService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping("/api")
public class WeatherController {
    private final WeatherService weatherService;

    @GetMapping("/weather")
    public ResponseEntity<?> getWeatherForCity(
            @RequestBody String city){

        String weather = weatherService.getWeather(city);

        return ResponseEntity.ok().body(weather);
    }
}
