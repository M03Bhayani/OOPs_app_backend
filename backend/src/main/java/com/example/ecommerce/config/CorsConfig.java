package com.example.ecommerce.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

/**
 * CORS (Cross-Origin Resource Sharing) Configuration
 * 
 * This configuration allows the Android mobile app to make API requests
 * to this backend server from different origins (domains/IPs).
 * 
 * Without this, the Android app would be blocked by browser security policies.
 */
@Configuration
public class CorsConfig {

    /**
     * Creates a CORS filter that allows all origins, methods, and headers
     * 
     * This is suitable for development. For production, you should restrict
     * allowed origins to your specific Android app domain/IP.
     * 
     * @return CorsFilter configured to allow cross-origin requests
     */
    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();
        
        // Allow all origins (for development)
        // In production, specify your Android app's domain
        config.setAllowCredentials(true);
        config.addAllowedOriginPattern("*");
        config.addAllowedHeader("*");
        config.addAllowedMethod("GET");
        config.addAllowedMethod("POST");
        config.addAllowedMethod("PUT");
        config.addAllowedMethod("DELETE");
        config.addAllowedMethod("OPTIONS");
        
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}

