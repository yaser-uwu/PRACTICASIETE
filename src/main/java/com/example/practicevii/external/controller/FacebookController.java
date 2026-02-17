package com.example.practicevii.external.controller;

import com.example.practicevii.external.service.FacebookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/external/facebook")
public class FacebookController {

    @Autowired
    private FacebookService facebookService;

    @GetMapping("/user-info")
    public Mono<String> getUserInfo(@RequestParam String accessToken) {
        return facebookService.getUserInfo(accessToken);
    }

    @GetMapping("/user-posts")
    public Mono<String> getUserPosts(@RequestParam String accessToken) {
        return facebookService.getUserPosts(accessToken);
    }
}