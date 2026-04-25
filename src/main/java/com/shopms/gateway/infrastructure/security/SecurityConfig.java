package com.shopms.gateway.infrastructure.security;

import java.nio.charset.StandardCharsets;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.oauth2.jwt.NimbusReactiveJwtDecoder;
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        return http
                .csrf(csrf -> csrf.disable())
                .authorizeExchange(authorize -> authorize
                    .pathMatchers(HttpMethod.OPTIONS).permitAll()
                    .pathMatchers("/actuator/health").permitAll()

                    .pathMatchers(HttpMethod.POST, "/api/auth/login").permitAll()
                    .pathMatchers("/api/auth/**").authenticated()

                    .pathMatchers(HttpMethod.POST, "/api/customers").permitAll()
                    .pathMatchers(HttpMethod.GET, "/api/customers/**").permitAll()
                    .pathMatchers("/api/customers/**").authenticated()

                    .pathMatchers(HttpMethod.GET, "/api/products/**").permitAll()
                    .pathMatchers("/api/products/**").authenticated()

                    .pathMatchers("/api/purchases/**").authenticated()

                    .anyExchange().authenticated()
                )
                .oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults()))
                .build();
    }

    @Bean
    public ReactiveJwtDecoder reactiveJwtDecoder(@Value("${app.security.jwt-secret}") String secret) {
        byte[] secretBytes = secret.getBytes(StandardCharsets.UTF_8);
        SecretKey key = new SecretKeySpec(secretBytes.length >= 32
                ? secretBytes
                : (secret + "-jwt-secret-padding-to-32-bytes").substring(0, 32).getBytes(StandardCharsets.UTF_8),
                "HmacSHA256");
        return NimbusReactiveJwtDecoder.withSecretKey(key).build();
    }
}
