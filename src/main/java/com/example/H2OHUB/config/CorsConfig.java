package com.example.H2OHUB.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {

    @Value("${app.cors.origins:*}")
    private String[] allowedOrigins;

    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();

        config.setAllowCredentials(true);
        config.addAllowedOriginPattern("*"); // This allows all origins with credentials
        // OR use this line instead if you don't need credentials:
        // config.setAllowedOrigins(java.util.Arrays.asList(allowedOrigins));

        config.addAllowedHeader("*");
        config.addAllowedMethod("*"); // GET, POST, PUT, DELETE, etc.

        source.registerCorsConfiguration("/api/**", config);
        source.registerCorsConfiguration("/h2-console/**", config); // optional: for H2 console
        return new CorsFilter(source);
    }
}