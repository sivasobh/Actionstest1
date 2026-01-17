package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String index() {
        return "Welcome to Java Web Application!";
    }

    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
        return "Hello, " + name + "!";
    }

    @GetMapping("/api/status")
    public String status() {
        return "Application is running successfully!";
    }

    @PostMapping("/api/greet")
    public String greet(@RequestParam(value = "message", defaultValue = "Greetings") String message) {
        return "Message received: " + message;
    }
}
