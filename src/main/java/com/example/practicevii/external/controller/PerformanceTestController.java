package com.example.practicevii.external.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/api/performance")
public class PerformanceTestController {

    // Endpoint ligero - respuesta rápida
    @GetMapping("/light")
    public Map<String, Object> lightEndpoint() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Respuesta ligera");
        response.put("timestamp", System.currentTimeMillis());
        response.put("data", generateData(10));
        return response;
    }

    // Endpoint medio - procesamiento moderado
    @GetMapping("/medium")
    public Map<String, Object> mediumEndpoint() throws InterruptedException {
        TimeUnit.MILLISECONDS.sleep(100); // Simular procesamiento

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Respuesta media");
        response.put("timestamp", System.currentTimeMillis());
        response.put("data", generateData(100));
        return response;
    }

    // Endpoint pesado - procesamiento intensivo
    @GetMapping("/heavy")
    public Map<String, Object> heavyEndpoint() throws InterruptedException {
        TimeUnit.MILLISECONDS.sleep(500); // Simular procesamiento pesado

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Respuesta pesada");
        response.put("timestamp", System.currentTimeMillis());
        response.put("data", generateData(1000));
        response.put("computation", performHeavyComputation());
        return response;
    }

    // Endpoint con parámetros - simular consulta con filtros
    @GetMapping("/query")
    public Map<String, Object> queryEndpoint(
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "0") int offset) {

        Map<String, Object> response = new HashMap<>();
        response.put("limit", limit);
        response.put("offset", offset);
        response.put("results", generateData(limit));
        response.put("timestamp", System.currentTimeMillis());
        return response;
    }

    // POST endpoint - simular creación de datos
    @PostMapping("/create")
    public Map<String, Object> createEndpoint(@RequestBody Map<String, Object> data) {
        Map<String, Object> response = new HashMap<>();
        response.put("created", true);
        response.put("id", UUID.randomUUID().toString());
        response.put("data", data);
        response.put("timestamp", System.currentTimeMillis());
        return response;
    }

    // Helpers
    private List<Map<String, Object>> generateData(int count) {
        List<Map<String, Object>> data = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            Map<String, Object> item = new HashMap<>();
            item.put("id", i);
            item.put("name", "Item " + i);
            item.put("value", Math.random() * 1000);
            data.add(item);
        }
        return data;
    }

    private double performHeavyComputation() {
        double result = 0;
        for (int i = 0; i < 1000000; i++) {
            result += Math.sqrt(i) * Math.sin(i);
        }
        return result;
    }
}