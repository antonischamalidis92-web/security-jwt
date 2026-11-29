package com.example.security_jwt.service.user;

import com.example.security_jwt.dto.ChangePasswordRequestDTO;

import java.security.Principal;

public interface UserService {
    void changePassword(ChangePasswordRequestDTO request, Principal connectedUser);
}
