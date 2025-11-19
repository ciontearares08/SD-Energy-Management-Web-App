package com.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> {})
                .authorizeHttpRequests(auth -> auth

                        // 🔓 Public endpoints (no token needed)
                        .requestMatchers(
                                "/auth/**",
                                "/v3/api-docs/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/actuator/**"
                        ).permitAll()

                        // -----------------------------------------------------
                        // 🔥 CLIENT / USER — DOAR device-urile ASIGNATE LUI
                        //  /devices/user/{userId}
                        // -----------------------------------------------------
                        .requestMatchers(HttpMethod.GET, "/devices/user/**")
                        .hasAnyRole("USER", "CLIENT")

                        // -----------------------------------------------------
                        // 🔥 ADMIN — FULL ACCESS
                        // -----------------------------------------------------
                        // Admin poate vedea toate device-urile
                        .requestMatchers(HttpMethod.GET, "/devices/**").hasRole("ADMIN")

                        // Admin poate crea / modifica / șterge device-uri
                        .requestMatchers(HttpMethod.POST, "/devices/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/devices/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/devices/**").hasRole("ADMIN")

                        // Admin poate asigna device unui user
                        .requestMatchers("/devices/assign/**").hasRole("ADMIN")

                        // Tot restul necesită autentificare
                        .anyRequest().authenticated()
                )
                .formLogin(f -> f.disable())
                .httpBasic(b -> b.disable());

        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
