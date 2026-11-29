package com.example.security_jwt.dto;

import com.example.security_jwt.annotation.ValidEmail;
import jakarta.validation.constraints.NotBlank;

public record AuthonticationRequestDTO(
        @NotBlank(message= "Το email είναι υποχρεωτικό")
        @ValidEmail
        String email,
        @NotBlank(message = "Το password είναι υποχρεωτικό")
        String password
) { }
