package com.healthcare.security;

import com.healthcare.filterJwt.filterCheck;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.filter.CompositeFilter;

import javax.swing.*;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {
    private final filterCheck check;
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http){
        return http.cors(AbstractHttpConfigurer::disable)
                .csrf(c->c.disable())
                .authorizeHttpRequests(a->a
                        .requestMatchers("/login","/register").permitAll()
                        .requestMatchers("/patient","/appointment").hasRole("USER")
                        .requestMatchers("/doctor").hasRole("ADMIN")
                        .anyRequest().authenticated())
                .sessionManagement((sm)->sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(check, UsernamePasswordAuthenticationFilter.class)
                .build();
    }
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration){
        return configuration.getAuthenticationManager();
    }
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
