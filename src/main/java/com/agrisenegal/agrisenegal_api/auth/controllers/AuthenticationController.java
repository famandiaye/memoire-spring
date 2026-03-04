package com.agrisenegal.agrisenegal_api.auth.controllers;

import com.agrisenegal.agrisenegal_api.auth.dto.AuthenticationRequest;
import com.agrisenegal.agrisenegal_api.auth.dto.AuthenticationResponse;
import com.agrisenegal.agrisenegal_api.auth.dto.RegisterRequest;
import com.agrisenegal.agrisenegal_api.auth.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
// Autorise explicitement Angular pendant le développement
@CrossOrigin(origins = "http://localhost:4200")
public class AuthenticationController {

    private final AuthService authenticationService;

    @PostMapping("/register")
    public ResponseEntity<AuthenticationResponse> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authenticationService.register(request));
    }

    /**
     * Note: Si ton service Angular appelle /authenticate, change /login en /authenticate
     * ou vice-versa pour que ça corresponde.
     */
    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> login(@RequestBody AuthenticationRequest request) {
        return ResponseEntity.ok(authenticationService.authenticate(request));
    }
}