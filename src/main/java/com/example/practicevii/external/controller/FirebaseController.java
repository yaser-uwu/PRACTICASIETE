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

    // GET: Obtener todos los registros de una colección
    @GetMapping("/{collection}")
    public Mono<String> getAllData(@PathVariable String collection) {
        System.out.println("=== CONTROLLER: Recibido GET para colección: " + collection);
        return firebaseService.getAllData(collection);
    }

    // GET: Obtener un registro específico
    @GetMapping("/{collection}/{id}")
    public Mono<String> getData(
            @PathVariable String collection,
            @PathVariable String id) {
        System.out.println("=== CONTROLLER: Recibido GET para: " + collection + "/" + id);
        return firebaseService.getData(collection, id);
    }

    // POST: Crear un nuevo registro
    @PostMapping("/{collection}")
    public Mono<String> createData(
            @PathVariable String collection,
            @RequestBody Map<String, Object> data) {
        System.out.println("=== CONTROLLER: Recibido POST para: " + collection);
        return firebaseService.createData(collection, data);
    }

    // PUT: Actualizar completamente un registro
    @PutMapping("/{collection}/{id}")
    public Mono<String> updateData(
            @PathVariable String collection,
            @PathVariable String id,
            @RequestBody Map<String, Object> data) {
        System.out.println("=== CONTROLLER: Recibido PUT para: " + collection + "/" + id);
        return firebaseService.updateData(collection, id, data);
    }

    // PATCH: Actualizar parcialmente un registro
    @PatchMapping("/{collection}/{id}")
    public Mono<String> patchData(
            @PathVariable String collection,
            @PathVariable String id,
            @RequestBody Map<String, Object> data) {
        System.out.println("=== CONTROLLER: Recibido PATCH para: " + collection + "/" + id);
        return firebaseService.patchData(collection, id, data);
    }

    // DELETE: Eliminar un registro
    @DeleteMapping("/{collection}/{id}")
    public Mono<String> deleteData(
            @PathVariable String collection,  // <-- Aquí estaba el error
            @PathVariable String id) {
        System.out.println("=== CONTROLLER: Recibido DELETE para: " + collection + "/" + id);
        return firebaseService.deleteData(collection, id);
    }
}