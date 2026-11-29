package com.example.security_jwt.controller;

import com.example.security_jwt.dto.ChangePasswordRequestDTO;
import com.example.security_jwt.service.user.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @PutMapping
    public ResponseEntity<?> changePassword(@Valid @RequestBody ChangePasswordRequestDTO request, Principal connectedUser) {
        service.changePassword(request, connectedUser);
        return ResponseEntity.ok(Map.of("message", "Password changed successfully"));
    }
}