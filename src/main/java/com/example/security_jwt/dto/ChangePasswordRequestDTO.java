package com.example.security_jwt.dto;

import com.example.security_jwt.annotation.PasswordMatches;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ChangePasswordRequestDTO(
        @NotBlank(message = "Ο τρέχων κωδικός είναι υποχρεωτικός")
        String currentPassword,
         @NotNull(message = "Τα στοιχεία κωδικού είναι υποχρεωτικά")
         @Valid
         @PasswordMatches
         PasswordRequestDTO passwordRequestDTO)
{ }
