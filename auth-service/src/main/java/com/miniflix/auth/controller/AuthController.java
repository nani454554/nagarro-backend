package com.miniflix.auth.controller;

import com.miniflix.auth.dto.AuthRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody AuthRequest req) {
        return Map.of("token", "dummy-jwt-token");
    }

    @PostMapping("/register")
    public Map<String, String> register(@RequestBody AuthRequest req) {
        return Map.of("status", "User registered");
    }
}
