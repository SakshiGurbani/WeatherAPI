
package com.example.weather.service;

import com.example.weather.dto.WeatherResponseDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.json.JSONObject;

@Service
public class WeatherServiceImpl implements WeatherService {

    @Value("${openweather.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public WeatherResponseDTO getWeatherData(double lat, double lon) {
        String url = String.format("https://api.openweathermap.org/data/2.5/weather?lat=%s&lon=%s&appid=%s&units=metric",
                lat, lon, apiKey
        );

        String response = restTemplate.getForObject(url, String.class);
        JSONObject json = new JSONObject(response);

        WeatherResponseDTO dto = new WeatherResponseDTO();
        dto.setLocationName(json.getString("name"));
        dto.setWeatherCondition(json.getJSONArray("weather").getJSONObject(0).getString("main"));
        dto.setTemperature(json.getJSONObject("main").getDouble("temp"));
        return dto;
    }

}
