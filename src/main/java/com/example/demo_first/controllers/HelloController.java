package com.example.demo_first.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/")
    public String home() {
        return  "Hello world!";
    }

    @GetMapping("/api/greet")
    public String greet() {
        return "Привет из Spring Boot";
    }
}
