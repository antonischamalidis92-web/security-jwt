package com.example.security_jwt.dto;

import jakarta.validation.constraints.NotBlank;

public record PasswordRequestDTO(
        @NotBlank(message="To password είναι υποχρεωτικό")
        String password,
        @NotBlank(message="To confirm password είναι υποχρεωτικό")
        String confirmPassword
) {
}
