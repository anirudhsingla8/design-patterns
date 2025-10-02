package com.learning.controller;

import com.learning.service.DemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.HashMap;
import java.util.Map;

/**
 * Spring Boot REST Controller demonstrating OOP concepts and Design Patterns
 * 
 * This controller provides endpoints to demonstrate:
 * - OOP principles (Encapsulation, Inheritance, Polymorphism, Abstraction)
 * - Major design patterns implemented in the project
 */
@RestController
@RequestMapping("/api/learning")
@CrossOrigin(origins = "*")
public class LearningController {
    
    @Autowired
    private DemoService demoService;
    
    /**
     * Welcome endpoint
     */
    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> welcome() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Welcome to Java Spring Boot Learning Application!");
        response.put("description", "This application demonstrates OOP concepts and Design Patterns");
        response.put("availablePatterns", demoService.getAvailablePatterns());
        response.put("endpoints", Map.of(
            "OOP Concepts", "/api/learning/oop",
            "All Patterns", "/api/learning/patterns",
            "Specific Pattern", "/api/learning/patterns/{patternName}"
        ));
        return ResponseEntity.ok(response);
    }
    
    /**
     * Get all available patterns
     */
    @GetMapping("/patterns")
    public ResponseEntity<Map<String, String>> getAvailablePatterns() {
        return ResponseEntity.ok(demoService.getAvailablePatterns());
    }
    
    /**
     * Demonstrate OOP concepts
     */
    @GetMapping("/oop")
    public ResponseEntity<Map<String, String>> demonstrateOOP() {
        try {
            Map<String, String> result = demoService.demonstrateOOP();
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to demonstrate OOP concepts: " + e.getMessage()));
        }
    }
    
    /**
     * Demonstrate Singleton pattern
     */
    @GetMapping("/patterns/singleton")
    public ResponseEntity<Map<String, String>> demonstrateSingleton() {
        try {
            Map<String, String> result = demoService.demonstrateSingleton();
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to demonstrate Singleton pattern: " + e.getMessage()));
        }
    }
    
    /**
     * Demonstrate Factory pattern
     */
    @GetMapping("/patterns/factory")
    public ResponseEntity<Map<String, String>> demonstrateFactory() {
        try {
            Map<String, String> result = demoService.demonstrateFactory();
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to demonstrate Factory pattern: " + e.getMessage()));
        }
    }
    
    /**
     * Demonstrate Strategy pattern
     */
    @GetMapping("/patterns/strategy")
    public ResponseEntity<Map<String, String>> demonstrateStrategy() {
        try {
            Map<String, String> result = demoService.demonstrateStrategy();
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to demonstrate Strategy pattern: " + e.getMessage()));
        }
    }
    
    /**
     * Demonstrate Observer pattern
     */
    @GetMapping("/patterns/observer")
    public ResponseEntity<Map<String, String>> demonstrateObserver() {
        try {
            Map<String, String> result = demoService.demonstrateObserver();
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to demonstrate Observer pattern: " + e.getMessage()));
        }
    }
    
    /**
     * Demonstrate Builder pattern
     */
    @GetMapping("/patterns/builder")
    public ResponseEntity<Map<String, String>> demonstrateBuilder() {
        try {
            Map<String, String> result = demoService.demonstrateBuilder();
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to demonstrate Builder pattern: " + e.getMessage()));
        }
    }
    
    /**
     * Demonstrate Decorator pattern
     */
    @GetMapping("/patterns/decorator")
    public ResponseEntity<Map<String, String>> demonstrateDecorator() {
        try {
            Map<String, String> result = demoService.demonstrateDecorator();
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to demonstrate Decorator pattern: " + e.getMessage()));
        }
    }
    
    /**
     * Demonstrate Adapter pattern
     */
    @GetMapping("/patterns/adapter")
    public ResponseEntity<Map<String, String>> demonstrateAdapter() {
        try {
            Map<String, String> result = demoService.demonstrateAdapter();
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to demonstrate Adapter pattern: " + e.getMessage()));
        }
    }
    
    /**
     * Demonstrate Template Method pattern
     */
    @GetMapping("/patterns/template")
    public ResponseEntity<Map<String, String>> demonstrateTemplate() {
        try {
            Map<String, String> result = demoService.demonstrateTemplate();
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to demonstrate Template Method pattern: " + e.getMessage()));
        }
    }
    
    /**
     * Demonstrate Command pattern
     */
    @GetMapping("/patterns/command")
    public ResponseEntity<Map<String, String>> demonstrateCommand() {
        try {
            Map<String, String> result = demoService.demonstrateCommand();
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to demonstrate Command pattern: " + e.getMessage()));
        }
    }
    
    /**
     * Demonstrate Proxy pattern
     */
    @GetMapping("/patterns/proxy")
    public ResponseEntity<Map<String, String>> demonstrateProxy() {
        try {
            Map<String, String> result = demoService.demonstrateProxy();
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to demonstrate Proxy pattern: " + e.getMessage()));
        }
    }
    
    /**
     * Demonstrate Facade pattern
     */
    @GetMapping("/patterns/facade")
    public ResponseEntity<Map<String, String>> demonstrateFacade() {
        try {
            Map<String, String> result = demoService.demonstrateFacade();
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to demonstrate Facade pattern: " + e.getMessage()));
        }
    }
    
    /**
     * Dynamic pattern demonstration endpoint
     */
    @GetMapping("/patterns/{patternName}")
    public ResponseEntity<Map<String, String>> demonstratePattern(@PathVariable String patternName) {
        try {
            Map<String, String> result;
            
            switch (patternName.toLowerCase()) {
                case "oop":
                    result = demoService.demonstrateOOP();
                    break;
                case "singleton":
                    result = demoService.demonstrateSingleton();
                    break;
                case "factory":
                    result = demoService.demonstrateFactory();
                    break;
                case "strategy":
                    result = demoService.demonstrateStrategy();
                    break;
                case "observer":
                    result = demoService.demonstrateObserver();
                    break;
                case "builder":
                    result = demoService.demonstrateBuilder();
                    break;
                case "decorator":
                    result = demoService.demonstrateDecorator();
                    break;
                case "adapter":
                    result = demoService.demonstrateAdapter();
                    break;
                case "template":
                    result = demoService.demonstrateTemplate();
                    break;
                case "command":
                    result = demoService.demonstrateCommand();
                    break;
                case "proxy":
                    result = demoService.demonstrateProxy();
                    break;
                case "facade":
                    result = demoService.demonstrateFacade();
                    break;
                default:
                    return ResponseEntity.status(HttpStatus.NOT_FOUND)
                            .body(Map.of("error", "Pattern '" + patternName + "' not found. Available patterns: " + 
                                  String.join(", ", demoService.getAvailablePatterns().keySet())));
            }
            
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to demonstrate " + patternName + " pattern: " + e.getMessage()));
        }
    }
    
    /**
     * Run all demonstrations
     */
    @GetMapping("/demo/all")
    public ResponseEntity<Map<String, Object>> demonstrateAll() {
        try {
            Map<String, Object> response = new HashMap<>();
            
            response.put("success", true);
            response.put("message", "All Design Patterns Demonstration");
            
            Map<String, Object> allPatterns = new HashMap<>();
            allPatterns.put("OOP_Concepts", demoService.demonstrateOOP());
            allPatterns.put("Singleton", demoService.demonstrateSingleton());
            allPatterns.put("Factory", demoService.demonstrateFactory());
            allPatterns.put("Strategy", demoService.demonstrateStrategy());
            allPatterns.put("Observer", demoService.demonstrateObserver());
            allPatterns.put("Builder", demoService.demonstrateBuilder());
            allPatterns.put("Decorator", demoService.demonstrateDecorator());
            allPatterns.put("Adapter", demoService.demonstrateAdapter());
            allPatterns.put("Template_Method", demoService.demonstrateTemplate());
            allPatterns.put("Command", demoService.demonstrateCommand());
            allPatterns.put("Proxy", demoService.demonstrateProxy());
            allPatterns.put("Facade", demoService.demonstrateFacade());
            
            response.put("demonstrations", allPatterns);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to run all demonstrations: " + e.getMessage()));
        }
    }
}
