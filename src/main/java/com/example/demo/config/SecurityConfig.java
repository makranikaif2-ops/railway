package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                     "/index", "/search", "/train-details",
                    "/booking", "/payment", "/profile",
                    "/pnr", "/login", "/signup", "/about",
                    "/css/**", "/js/**", "/video/**"
                ).permitAll()
                .anyRequest().authenticated()
            );

        return http.build();
    }
}
