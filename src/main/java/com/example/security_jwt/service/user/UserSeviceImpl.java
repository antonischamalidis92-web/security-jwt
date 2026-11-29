package com.example.security_jwt.service.user;

import com.example.security_jwt.dto.ChangePasswordRequestDTO;
import com.example.security_jwt.exception.WrongCurrentPasswordException;
import com.example.security_jwt.model.UserProfile;
import com.example.security_jwt.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.Principal;


@Service
@RequiredArgsConstructor
public class UserSeviceImpl implements UserService{

    private final PasswordEncoder passwordEncoder;
    private final UserProfileRepository userProfileRepository;

    @Override
    public void changePassword(ChangePasswordRequestDTO request, Principal connectedUser) {
       var userProfile = (UserProfile) ((UsernamePasswordAuthenticationToken) connectedUser).getPrincipal();
        if (!passwordEncoder.matches(request.currentPassword(), userProfile.getPassword())) {
            throw new WrongCurrentPasswordException("Wrong current password!");
        }
        userProfile.setPassword(passwordEncoder.encode(request.passwordRequestDTO().password()));
        userProfileRepository.save(userProfile);
    }
}
