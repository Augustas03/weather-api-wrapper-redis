package com.augustas.weatherapiredis.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class WeatherService {

    private final RestClient restClient;

    @Value("${api.key}")
    private String key;


    public WeatherService(RestClient.Builder restClientBuilder, @Value("${url}") String url){
        this.restClient = restClientBuilder.baseUrl(url).build();
    }

    @Cacheable(value = "weatherCache", key = "#city")
    public String getWeather(String city) {
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/{city}")
                        .queryParam("key", key)
                        .build(city))
                .retrieve()
                .body(String.class);
    }


}
