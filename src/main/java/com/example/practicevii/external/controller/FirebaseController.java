package com.example.practicevii.external.controller;

import com.example.practicevii.external.service.FirebaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping("/api/external/firebase")
public class FirebaseController {
    @Autowired
    private FirebaseService firebaseService;
    @GetMapping("/{collection}")
    public Mono<String> getAllData(@PathVariable String collection) {
        return firebaseService.getAllData(collection);
    }
    @GetMapping("/{collection}/{id}")
    public Mono<String> getData(
            @PathVariable String collection,
            @PathVariable String id) {
        return firebaseService.getData(collection, id);
    }
    @PostMapping("/{collection}")
    public Mono<String> createData(
            @PathVariable String collection,
            @RequestBody Map<String, Object> data) {
        return firebaseService.createData(collection, data);
    }
    @PutMapping("/{collection}/{id}")
    public Mono<String> updateData(
            @PathVariable String collection,
            @PathVariable String id,
            @RequestBody Map<String, Object> data) {
        return firebaseService.updateData(collection, id, data);
    }
    @PatchMapping("/{collection}/{id}")
    public Mono<String> patchData(
            @PathVariable String collection,
            @PathVariable String id,
            @RequestBody Map<String, Object> data) {
        return firebaseService.patchData(collection, id, data);
    }
    @DeleteMapping("/{collection}/{id}")
    public Mono<String> deleteData(
            @PathVariable String collection,
            @PathVariable String id) {
        return firebaseService.deleteData(collection, id);
    }
}