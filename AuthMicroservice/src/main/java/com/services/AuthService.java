package com.services;

import com.entities.UserCredential;
import com.repositories.UserCredentialRepository;
import com.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.http.HttpStatus;
import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    @Autowired
    private UserCredentialRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public Map<String, String> register(String username, String password, String role) {

        // Verificăm dacă username există deja
        if (repository.findByUsername(username).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Username already exists");
        }

        String normalizedRole = role.toUpperCase();

        UserCredential user = new UserCredential(
                username,
                passwordEncoder.encode(password),
                normalizedRole
        );

        repository.save(user);

        // returnăm ID-ul
        return Map.of("id", user.getId().toString());
    }





    public String login(String username, String password) {

        UserCredential user = repository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Invalid username or password"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Invalid username or password");
        }

        Map<String, Object> claims = new HashMap<>();
        claims.put("sub", username);
        claims.put("role", user.getRole());   // ADMIN / CLIENT
        claims.put("userId", user.getId().toString());

        return jwtUtil.generateToken(claims);
    }
}
