package com.controllers;

import com.dtos.CreateCredentialsRequest;
import com.dtos.LoginRequestDTO;
import com.services.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody CreateCredentialsRequest request) {
        return ResponseEntity.ok(authService.register(
                request.getUsername(),
                request.getPassword(),
                request.getRole()
        ));
    }


    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody LoginRequestDTO request) {

        String token = authService.login(request.getUsername(), request.getPassword());
        return ResponseEntity.ok(Map.of("token", token));
    }
}
