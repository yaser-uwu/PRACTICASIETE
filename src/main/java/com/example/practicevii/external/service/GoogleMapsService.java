package com.example.practicevii.external.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class GoogleMapsService {

    private final WebClient webClient;

    @Value("${google.maps.api.key}")
    private String apiKey;

    public GoogleMapsService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder
                .baseUrl("https://maps.googleapis.com/maps/api")
                .build();
    }

    // Geocoding: Convertir dirección a coordenadas
    public Mono<String> geocode(String address) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/geocode/json")
                        .queryParam("address", address)
                        .queryParam("key", apiKey)
                        .build())
                .retrieve()
                .bodyToMono(String.class);
    }

    // Distancia entre dos puntos
    public Mono<String> getDistance(String origin, String destination) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/distancematrix/json")
                        .queryParam("origins", origin)
                        .queryParam("destinations", destination)
                        .queryParam("key", apiKey)
                        .build())
                .retrieve()
                .bodyToMono(String.class);
    }

    // Buscar lugares cercanos
    public Mono<String> nearbySearch(double lat, double lng, int radius, String type) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/place/nearbysearch/json")
                        .queryParam("location", lat + "," + lng)
                        .queryParam("radius", radius)
                        .queryParam("type", type)
                        .queryParam("key", apiKey)
                        .build())
                .retrieve()
                .bodyToMono(String.class);
    }
}