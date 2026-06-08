package com.catspace.backend.service;

import com.catspace.backend.dto.LoginRequestDTO;
import com.catspace.backend.dto.UserRegisterRequestDTO;
import com.catspace.backend.dto.UserResponseDTO;

public interface UserService {
    UserResponseDTO registerUser(UserRegisterRequestDTO registrationDTO);
    UserResponseDTO getUserById(Long id);
    UserResponseDTO verifyCredentials(LoginRequestDTO loginRequest);
}
