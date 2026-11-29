package com.example.security_jwt.dto;

import jakarta.validation.constraints.NotBlank;

public record PasswordRequestDTO(
        @NotBlank(message="The password is required.")
        String password,
        @NotBlank(message="The  confirm password is required.")
        String confirmPassword
) {
}
