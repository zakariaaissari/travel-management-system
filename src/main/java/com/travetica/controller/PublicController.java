package com.travetica.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/public")
public class PublicController {

    @GetMapping("/health")
    public String healthCheck() {
        return "Travel Management System is running!";
    }

    @GetMapping("/info")
    public String getInfo() {
        return "Welcome to Travel Management System API";
    }
}
