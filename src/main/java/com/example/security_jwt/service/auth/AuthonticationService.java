package com.example.security_jwt.service.auth;

import com.example.security_jwt.dto.AuthonticationRequestDTO;
import com.example.security_jwt.dto.UserProfileRequestDTO;
import org.springframework.security.core.Authentication;


public interface AuthonticationService {

    Authentication authenticate(AuthonticationRequestDTO authonticationRequestDTO);
    String generateToken(String email);
    void registerUser(UserProfileRequestDTO userRequestDto);

}
