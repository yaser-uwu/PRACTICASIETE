package com.example.practicevii.external.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class FacebookService {

    private final WebClient webClient;

    @Value("${facebook.app.id}")
    private String appId;

    @Value("${facebook.app.secret}")
    private String appSecret;

    public FacebookService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder
                .baseUrl("https://graph.facebook.com/v18.0")
                .build();
    }

    // Obtener info del usuario
    public Mono<String> getUserInfo(String accessToken) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/me")
                        .queryParam("fields", "id,name,email,picture")
                        .queryParam("access_token", accessToken)
                        .build())
                .retrieve()
                .bodyToMono(String.class);
    }

    // Obtener posts del usuario
    public Mono<String> getUserPosts(String accessToken) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/me/posts")
                        .queryParam("access_token", accessToken)
                        .build())
                .retrieve()
                .bodyToMono(String.class);
    }
}