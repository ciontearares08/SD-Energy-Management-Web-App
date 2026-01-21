package com.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.cors.CorsConfigurationSource;
import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. Dezactivăm CSRF (nu e necesar pentru acest tip de arhitectură stateless/websocket)
                .csrf(csrf -> csrf.disable())

                // 2. Activăm CORS folosind configurația de mai jos
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))

                // 3. Reguli de autorizare
                .authorizeHttpRequests(auth -> auth
                        // Permitem acces liber la handshake-ul WebSocket
                        // FĂRĂ asta, primești 401 Unauthorized la conectare
                        .requestMatchers("/ws/**").permitAll()

                        // Orice alt request (dacă ai controllere REST) poate rămâne securizat sau liber, după caz
                        .anyRequest().permitAll()
                );

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        // Permitem accesul de la Frontend-ul tău
        configuration.setAllowedOrigins(List.of("http://localhost:5173"));

        // Permitem orice metodă (GET, POST, etc.)
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));

        // Permitem orice header (inclusiv Authorization, Content-Type)
        configuration.setAllowedHeaders(List.of("*"));

        // Permitem trimiterea de cookies/credentials (critic pentru WebSocket)
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}