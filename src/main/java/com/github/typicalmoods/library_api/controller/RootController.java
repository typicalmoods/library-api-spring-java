package com.github.typicalmoods.library_api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class RootController {
    
    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> root() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Welcome to Library API");
        response.put("version", "1.0.0");
        response.put("description", "API REST para gestión de librería");
        response.put("endpoints", Map.of(
                "health", "/health",
                "books", "/books",
                "search", "/books/search"
        ));
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("message", "Library API is running");
        return ResponseEntity.ok(response);
    }
}
