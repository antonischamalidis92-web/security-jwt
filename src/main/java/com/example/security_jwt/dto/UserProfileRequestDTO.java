package com.example.security_jwt.dto;

import com.example.security_jwt.annotation.PasswordMatches;
import com.example.security_jwt.annotation.ValidEmail;
import com.example.security_jwt.enums.Role;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Map;

public record UserProfileRequestDTO(
        @NotBlank(message= "Το email είναι υποχρεωτικό")
        @ValidEmail
        String email,
        @NotNull(message = "Τα στοιχεία κωδικού είναι υποχρεωτικά")
        @Valid
        @PasswordMatches
        PasswordRequestDTO passwordRequestDTO,
        @NotNull(message = "Ο ρόλος είναι υποχρεωτικός")
        Role role
) { }
