package com.cybershield.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/** Lightweight endpoint used to check whether the application is running. */
@RestController
public class HealthController {

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of(
                "application", "CyberShield",
                "status", "UP",
                "message", "CyberShield is running"
        );
    }
}
