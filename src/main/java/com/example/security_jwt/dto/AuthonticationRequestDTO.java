package com.example.security_jwt.dto;

import com.example.security_jwt.annotation.ValidEmail;
import jakarta.validation.constraints.NotBlank;

public record AuthonticationRequestDTO(
        @NotBlank(message= "Τhe email is required.")
        @ValidEmail
        String email,
        @NotBlank(message = "Τhe password is required.")
        String password
) { }
