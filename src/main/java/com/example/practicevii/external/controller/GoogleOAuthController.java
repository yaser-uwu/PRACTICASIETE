package com.example.practicevii.external.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/external/google-oauth")
public class GoogleOAuthController {

    // Endpoint que muestra el link de login
    @GetMapping("/login-url")
    public Map<String, String> getLoginUrl() {
        Map<String, String> response = new HashMap<>();
        response.put("loginUrl", "http://localhost:8080/oauth2/authorization/google");
        response.put("message", "Abre esta URL en tu navegador para iniciar sesión con Google");
        return response;
    }

    // Endpoint de éxito después del login
    @GetMapping("/success")
    public Map<String, Object> loginSuccess(@AuthenticationPrincipal OAuth2User principal) {
        if (principal == null) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "No autenticado");
            return error;
        }

        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put("name", principal.getAttribute("name"));
        userInfo.put("email", principal.getAttribute("email"));
        userInfo.put("picture", principal.getAttribute("picture"));
        userInfo.put("sub", principal.getAttribute("sub"));
        userInfo.put("allAttributes", principal.getAttributes());

        return userInfo;
    }

    // Endpoint para obtener info del usuario actual
    @GetMapping("/user-info")
    public Map<String, Object> getUserInfo(@AuthenticationPrincipal OAuth2User principal) {
        if (principal == null) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "No autenticado. Primero debes hacer login.");
            error.put("loginUrl", "http://localhost:8080/oauth2/authorization/google");
            return error;
        }

        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put("name", principal.getAttribute("name"));
        userInfo.put("email", principal.getAttribute("email"));
        userInfo.put("picture", principal.getAttribute("picture"));
        userInfo.put("locale", principal.getAttribute("locale"));

        return userInfo;
    }
}