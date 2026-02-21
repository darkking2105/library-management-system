package com.LibraryManagement.SLM11.config;

// ================================================================
// CONCEPT: Swagger for API Documentation — OpenAPI 3 config
// ================================================================

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI libraryOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Library Management API")
                        .version("1.0")
                        .description("REST API for Library System — books, students, borrows, auth, admin, librarian"));
    }
}
