package com.example.security_jwt.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/dashboard")
public class DashboardController {

    @GetMapping
    public String get() {
        return "welcome to dashboard!";
    }
    @PostMapping
    public String post() {
        return "you can create content!";
    }
    @PutMapping
    public String put() {
        return "you can update your content!";
    }
    @DeleteMapping
    public String delete() {
        return "you can delete your content!";
    }
}
