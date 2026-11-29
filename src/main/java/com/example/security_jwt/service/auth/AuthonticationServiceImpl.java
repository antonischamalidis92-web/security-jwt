package com.example.security_jwt.service.auth;

import com.example.security_jwt.dto.AuthonticationRequestDTO;
import com.example.security_jwt.dto.UserProfileRequestDTO;
import com.example.security_jwt.exception.EmailAlreadyExistsException;
import com.example.security_jwt.model.UserProfile;
import com.example.security_jwt.repository.UserProfileRepository;
import com.example.security_jwt.security.JwtUntil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthonticationServiceImpl implements AuthonticationService {

    private final UserProfileRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUntil jwtUntil;

    @Override
    public Authentication authenticate(AuthonticationRequestDTO authonticationRequestDTO) {
        return authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        authonticationRequestDTO.email(),
                        authonticationRequestDTO.password()
                )
        );
    }

    @Override
    public String generateToken(String email) {
        return jwtUntil.generateToken(email);
    }

    @Override
    public void registerUser(UserProfileRequestDTO userRequestDto) {
        if (userRepository.existsByEmail(userRequestDto.email())) {
            throw new EmailAlreadyExistsException("User already exists with this username :" + userRequestDto.email());
        }
        UserProfile newUserProfile = new UserProfile(
                null,
                userRequestDto.email(),
                passwordEncoder.encode(userRequestDto.passwordRequestDTO().password()),
                userRequestDto.role());
        userRepository.save(newUserProfile);

    }

}

