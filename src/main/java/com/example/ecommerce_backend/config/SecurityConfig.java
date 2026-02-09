package com.example.ecommerce_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable) // Postman/Swagger istekleri için CSRF'i kapat
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll() // Tüm isteklere (Login olmadan) izin ver
            )
            .formLogin(AbstractHttpConfigurer::disable) // Giriş ekranını devre dışı bırak
            .httpBasic(AbstractHttpConfigurer::disable); // Basic Auth kutusunu devre dışı bırak
        
        return http.build();
    }
}