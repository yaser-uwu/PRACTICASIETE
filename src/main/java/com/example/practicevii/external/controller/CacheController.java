package com.example.practicevii.external.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.CacheManager;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/cache")
public class CacheController {

    @Autowired
    private CacheManager cacheManager;

    // Ver todas las cachés disponibles
    @GetMapping("/names")
    public Map<String, Object> getCacheNames() {
        Map<String, Object> response = new HashMap<>();
        Collection<String> cacheNames = cacheManager.getCacheNames();
        response.put("caches", cacheNames);
        response.put("count", cacheNames.size());
        return response;
    }

    // Limpiar una caché específica
    @DeleteMapping("/clear/{cacheName}")
    public Map<String, String> clearCache(@PathVariable String cacheName) {
        Map<String, String> response = new HashMap<>();

        var cache = cacheManager.getCache(cacheName);
        if (cache != null) {
            cache.clear();
            response.put("status", "success");
            response.put("message", "Caché '" + cacheName + "' limpiada correctamente");
        } else {
            response.put("status", "error");
            response.put("message", "Caché '" + cacheName + "' no encontrada");
        }

        return response;
    }

    // Limpiar todas las cachés
    @DeleteMapping("/clear-all")
    public Map<String, String> clearAllCaches() {
        cacheManager.getCacheNames().forEach(cacheName -> {
            var cache = cacheManager.getCache(cacheName);
            if (cache != null) {
                cache.clear();
            }
        });

        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Todas las cachés han sido limpiadas");
        return response;
    }
}