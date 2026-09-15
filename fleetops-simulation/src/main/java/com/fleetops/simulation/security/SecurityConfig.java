package com.fleetops.simulation.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration)
            throws Exception {

        return configuration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                "/api/auth/**",
                                "/swagger-ui/**",
                                "/v3/api-docs/**",
                                "/ws/**",
                                "/api/test/**"
                        ).permitAll()

                        // ADMIN ONLY
                        .requestMatchers(
                                "/api/admin/**",
                                "/api/audit/**"
                        ).hasRole("ADMIN")

                        // ADMIN + MANAGER
                        .requestMatchers(
                                "/api/manager/**"
                        ).hasAnyRole("ADMIN", "MANAGER")

                        // ADMIN + MANAGER + DRIVER
                        .requestMatchers(
                                "/api/driver/**"
                        ).hasAnyRole(
                                "ADMIN",
                                "MANAGER",
                                "DRIVER"
                        )

                        // FleetOps Modules
                        .requestMatchers(
                                "/api/trucks/**",
                                "/api/telemetry/**"
                        ).hasAnyRole(
                                "ADMIN",
                                "MANAGER",
                                "DRIVER"
                        )
                        .requestMatchers("/api/simulation/**")
                        .hasAnyRole("ADMIN", "MANAGER")

                        .anyRequest()
                        .authenticated()
                )

                .addFilterBefore(
                        jwtFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}