
package com.example.weather.controller;


import com.example.weather.dto.WeatherResponseDTO;
import com.example.weather.service.WeatherService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/weather")
@Tag(name = "Weather API", description = "Get weather info from lat/lon")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping
    @Operation(summary = "Get weather info", description = "Provide latitude and longitude to get weather details.")
    public WeatherResponseDTO getWeather(
            @RequestParam double lat,
            @RequestParam double lon) {
        return weatherService.getWeatherData(lat, lon);
    }
}
