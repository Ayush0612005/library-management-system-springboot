package com.ayush.libraryManagement.controller;

import com.ayush.libraryManagement.dto.LoginRequest;
import com.ayush.libraryManagement.dto.LoginResponse;
import com.ayush.libraryManagement.security.JwtService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;
    private final String adminUsername;
    private final String adminPassword;

    public AuthController(
            JwtService jwtService,
            @Value("${library.admin.username}") String adminUsername,
            @Value("${library.admin.password}") String adminPassword) {

        this.jwtService = jwtService;
        this.adminUsername = adminUsername;
        this.adminPassword = adminPassword;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest request) {

        if (!adminUsername.equals(request.getUsername())
                || !adminPassword.equals(request.getPassword())) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid username or password");
        }

        String token = jwtService.generateToken(
                request.getUsername());

        return ResponseEntity.ok(new LoginResponse(token));
    }
}
