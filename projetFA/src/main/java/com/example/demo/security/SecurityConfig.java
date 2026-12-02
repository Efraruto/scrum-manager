package com.example.demo.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthFilter;
    private final AuthenticationProvider authenticationProvider;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Désactivé pour les API REST
                .authorizeHttpRequests(auth -> auth
                        // Tout le monde peut s'inscrire ou se connecter
                        .requestMatchers("/auth/**").permitAll()

                        // Product Owner : Gère le Backlog, les US et les Epics
                        .requestMatchers("/productBacklogs/**").hasRole("PRODUCT_OWNER")
                        .requestMatchers("/epics/**").hasRole("PRODUCT_OWNER")
                        .requestMatchers(HttpMethod.POST, "/userStories/**").hasRole("PRODUCT_OWNER")
                        .requestMatchers(HttpMethod.DELETE, "/userStories/**").hasRole("PRODUCT_OWNER")

                        // Scrum Master : Gère les Sprints
                        .requestMatchers("/sprintBacklogs/**").hasRole("SCRUM_MASTER")

                        // Développeurs (et SM) : Gèrent les tâches
                        .requestMatchers("/tasks/**").hasAnyRole("DEVELOPPEUR", "SCRUM_MASTER")

                        .anyRequest().authenticated()
                )
                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}