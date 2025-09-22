package com.stella.backend;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BackendApplication {

    public static void main(String[] args) {
        // Load environment variables from .env file
        try {
            Dotenv dotenv = Dotenv.configure()
                    .directory("./backend") // .env file location
                    .ignoreIfMissing() // Don't fail if .env doesn't exist in production
                    .load();

            // Set system properties for Spring Boot
            dotenv.entries().forEach(entry ->
                    System.setProperty(entry.getKey(), entry.getValue())
            );

        } catch (Exception e) {
            System.err.println("Warning: Could not load .env file: " + e.getMessage());
        }

        SpringApplication.run(BackendApplication.class, args);
    }
}