//package com.LibraryManagement.SLM11.config;
//
//
//// ================================================================
//// CORS Configuration — allows requests from ANY origin
//// Place this file in: src/main/java/com/library/config/CorsConfig.java
//// ================================================================
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.cors.CorsConfiguration;
//import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
//import org.springframework.web.filter.CorsFilter;
//
//@Configuration
//public class CorsConfig {
//
//    @Bean
//    public CorsFilter corsFilter() {
//
//        CorsConfiguration config = new CorsConfiguration();
//
//        // Allow requests from ANY origin (frontend, Postman, Swagger, etc.)
//        config.addAllowedOriginPattern("*");
//
//        // Allow these HTTP methods
//        config.addAllowedMethod("GET");
//        config.addAllowedMethod("POST");
//        config.addAllowedMethod("PUT");
//        config.addAllowedMethod("DELETE");
//        config.addAllowedMethod("OPTIONS");
//        config.addAllowedMethod("PATCH");
//
//        // Allow all headers (including Authorization for JWT)
//        config.addAllowedHeader("*");
//
//        // Allow Authorization header (needed for JWT Bearer token)
//        config.setAllowCredentials(true);
//
//        // How long browser caches the CORS preflight response (in seconds)
//        config.setMaxAge(3600L);
//
//        // Apply this config to ALL endpoints
//        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
//        source.registerCorsConfiguration("/**", config);
//
//        return new CorsFilter(source);
//    }
//}
