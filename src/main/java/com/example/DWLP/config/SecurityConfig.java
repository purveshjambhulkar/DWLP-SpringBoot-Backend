package com.example.DWLP.config;

import com.example.DWLP.config.oAuthConfig.GoogleIdTokenFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final GoogleIdTokenFilter googleIdTokenFilter;

    public SecurityConfig(GoogleIdTokenFilter googleIdTokenFilter) {
        this.googleIdTokenFilter = googleIdTokenFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/oauth-login").permitAll()
                        .anyRequest().authenticated()
                )
                .addFilterBefore(googleIdTokenFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }
}