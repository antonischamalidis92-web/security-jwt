package com.example.security_jwt.dto;

import com.example.security_jwt.annotation.PasswordMatches;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ChangePasswordRequestDTO(
        @NotBlank(message = "The current password is required.")
        String currentPassword,
         @NotNull(message = "Password details are required.")
         @Valid
         @PasswordMatches
         PasswordRequestDTO passwordRequestDTO)
{ }
