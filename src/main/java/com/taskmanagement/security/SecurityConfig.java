package com.taskmanagement.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                // Public endpoint - User registration
                .requestMatchers(HttpMethod.POST, "/users").permitAll()
                
                // ADMIN ONLY - User Management
                .requestMatchers(HttpMethod.GET, "/users").hasRole("ADMIN")
                .requestMatchers(HttpMethod.GET, "/users/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/users/**").hasRole("ADMIN")
                
                // ADMIN ONLY - Project Management
                .requestMatchers(HttpMethod.POST, "/projects").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/projects/**").hasRole("ADMIN")
                
                // ADMIN + USER - Project Viewing
                .requestMatchers(HttpMethod.GET, "/projects").authenticated()
                .requestMatchers(HttpMethod.GET, "/projects/**").authenticated()
                
                // ADMIN ONLY - Task Management (Sensitive)
                .requestMatchers(HttpMethod.GET, "/tasks").hasRole("ADMIN")
                .requestMatchers(HttpMethod.GET, "/tasks/user/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.GET, "/tasks/dashboard").hasRole("ADMIN")
                .requestMatchers(HttpMethod.GET, "/tasks/overdue").hasRole("ADMIN")
                .requestMatchers(HttpMethod.GET, "/tasks/status/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.GET, "/tasks/priority/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.GET, "/tasks/project/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.GET, "/tasks/search").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/tasks/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/tasks/*/assign/*").hasRole("ADMIN")
                
                // USER + ADMIN - My Tasks (User-specific)
                .requestMatchers(HttpMethod.GET, "/tasks/my").authenticated()
                .requestMatchers(HttpMethod.GET, "/tasks/my/**").authenticated()
                
                // USER + ADMIN - Task Operations (with ownership validation in service)
                .requestMatchers(HttpMethod.POST, "/tasks").authenticated()
                .requestMatchers(HttpMethod.GET, "/tasks/*").authenticated()
                .requestMatchers(HttpMethod.PUT, "/tasks/*").authenticated()
                
                // USER + ADMIN - Comments (with ownership validation in service)
                .requestMatchers(HttpMethod.POST, "/comments").authenticated()
                .requestMatchers(HttpMethod.POST, "/tasks/*/comments").authenticated()
                .requestMatchers(HttpMethod.GET, "/comments/**").authenticated()
                
                // All other requests require authentication
                .anyRequest().authenticated()
            )
            .httpBasic(basic -> {});
        
        return http.build();
    }
}
