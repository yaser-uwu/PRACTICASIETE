package com.example.practicevii.external.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping("/hello")
    public String hello() {
        System.out.println("=== TEST CONTROLLER EJECUTADO ===");
        return "Hello from Spring Boot!";
    }
}