package com.example.practicevii.external.controller;

import com.example.practicevii.external.service.GoogleMapsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/external/google-maps")
public class GoogleMapsController {

    @Autowired
    private GoogleMapsService googleMapsService;

    @GetMapping("/geocode")
    public Mono<String> geocode(@RequestParam String address) {
        return googleMapsService.geocode(address);
    }

    @GetMapping("/distance")
    public Mono<String> getDistance(
            @RequestParam String origin,
            @RequestParam String destination) {
        return googleMapsService.getDistance(origin, destination);
    }

    @GetMapping("/nearby")
    public Mono<String> nearbySearch(
            @RequestParam double lat,
            @RequestParam double lng,
            @RequestParam(defaultValue = "1000") int radius,
            @RequestParam(defaultValue = "restaurant") String type) {
        return googleMapsService.nearbySearch(lat, lng, radius, type);
    }
}