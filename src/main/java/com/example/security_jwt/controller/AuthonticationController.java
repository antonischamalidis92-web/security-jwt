package com.example.security_jwt.controller;

import com.example.security_jwt.dto.AuthonticationRequestDTO;
import com.example.security_jwt.dto.UserProfileRequestDTO;
import com.example.security_jwt.service.auth.AuthonticationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("api/v1/auth")
@RequiredArgsConstructor
public class AuthonticationController {

    private final AuthonticationService authonticationService;

        @PostMapping("/signin")
    public  String authenticationUser( @Valid @RequestBody AuthonticationRequestDTO authonticationRequest) {
        Authentication authentication = authonticationService.authenticate(authonticationRequest);
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String token = authonticationService.generateToken(userDetails.getUsername());
        return token;
    }

    @PostMapping("/signup")
    public ResponseEntity<?> registeUser(@Valid @RequestBody UserProfileRequestDTO userRequestDto) {
        authonticationService.registerUser(userRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message", "User registered successfully"));
    }
}
