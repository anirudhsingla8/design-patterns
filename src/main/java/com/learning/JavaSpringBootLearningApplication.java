package com.learning;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application Class
 * 
 * This class demonstrates the entry point of a Spring Boot application.
 * The @SpringBootApplication annotation is a convenience annotation that adds:
 * - @Configuration: Tags the class as a source of bean definitions
 * - @EnableAutoConfiguration: Tells Spring Boot to start adding beans based on classpath settings
 * - @ComponentScan: Tells Spring to look for other components, configurations, and services
 */
@SpringBootApplication
public class JavaSpringBootLearningApplication {

    public static void main(String[] args) {
        SpringApplication.run(JavaSpringBootLearningApplication.class, args);
        System.out.println("🚀 Java Spring Boot Learning Application Started!");
        System.out.println("📚 This application demonstrates OOP concepts and Design Patterns");
        System.out.println("🌐 Access the application at: http://localhost:8080");
    }
}
