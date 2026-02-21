package com.LibraryManagement.SLM11;

// ================================================================
// CONCEPT: Spring Boot — @SpringBootApplication (auto-config, component scan)
// CONCEPT: Inversion of Control (IOC) — Spring runs and creates/manages beans
// ================================================================

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
