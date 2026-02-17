package com.example.practicevii;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class PracticeviiApplication {

    public static void main(String[] args) {
        SpringApplication.run(PracticeviiApplication.class, args);
    }

}
