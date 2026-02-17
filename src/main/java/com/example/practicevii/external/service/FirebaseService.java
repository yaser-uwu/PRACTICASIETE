package com.example.practicevii.external.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service
public class FirebaseService {

    private final WebClient webClient;
    private final String firebaseUrl;

    public FirebaseService(@Value("${firebase.database.url}") String firebaseUrl,
                           WebClient.Builder webClientBuilder) {
        this.firebaseUrl = firebaseUrl;
        this.webClient = webClientBuilder
                .baseUrl(firebaseUrl)
                .build();

        System.out.println("=== FIREBASE URL CONFIGURADA: " + firebaseUrl);
    }

    @Cacheable(value = "firebaseData", key = "#collection")
    public Mono<String> getAllData(String collection) {
        System.out.println("=== LLAMANDO A FIREBASE GET (SIN CACHÉ): " + collection);
        return webClient.get()
                .uri("/" + collection + ".json")
                .retrieve()
                .bodyToMono(String.class);
    }

    @Cacheable(value = "firebaseUsers", key = "#collection + '-' + #id")
    public Mono<String> getData(String collection, String id) {
        System.out.println("=== LLAMANDO A FIREBASE GET BY ID (SIN CACHÉ): " + collection + "/" + id);
        return webClient.get()
                .uri("/" + collection + "/" + id + ".json")
                .retrieve()
                .bodyToMono(String.class);
    }

    @CacheEvict(value = "firebaseData", key = "#collection")
    public Mono<String> createData(String collection, Map<String, Object> data) {
        System.out.println("=== CREANDO EN FIREBASE (INVALIDA CACHÉ): " + collection);
        return webClient.post()
                .uri("/" + collection + ".json")
                .bodyValue(data)
                .retrieve()
                .bodyToMono(String.class);
    }

    // Actualizar un registro existente - INVALIDA CACHÉ
    @CacheEvict(value = {"firebaseData", "firebaseUsers"}, allEntries = true)
    public Mono<String> updateData(String collection, String id, Map<String, Object> data) {
        System.out.println("=== ACTUALIZANDO EN FIREBASE (INVALIDA CACHÉ): " + collection + "/" + id);
        return webClient.put()
                .uri("/" + collection + "/" + id + ".json")
                .bodyValue(data)
                .retrieve()
                .bodyToMono(String.class);
    }

    // Actualizar parcialmente (PATCH) - INVALIDA CACHÉ
    @CacheEvict(value = {"firebaseData", "firebaseUsers"}, allEntries = true)
    public Mono<String> patchData(String collection, String id, Map<String, Object> data) {
        System.out.println("=== PARCHEANDO EN FIREBASE (INVALIDA CACHÉ): " + collection + "/" + id);
        return webClient.patch()
                .uri("/" + collection + "/" + id + ".json")
                .bodyValue(data)
                .retrieve()
                .bodyToMono(String.class);
    }

    // Eliminar un registro - INVALIDA CACHÉ
    @CacheEvict(value = {"firebaseData", "firebaseUsers"}, allEntries = true)
    public Mono<String> deleteData(String collection, String id) {
        System.out.println("=== ELIMINANDO EN FIREBASE (INVALIDA CACHÉ): " + collection + "/" + id);
        return webClient.delete()
                .uri("/" + collection + "/" + id + ".json")
                .retrieve()
                .bodyToMono(String.class);
    }
}