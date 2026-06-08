package com.catspace.backend.service;

import com.catspace.backend.dto.LoginRequestDTO;
import com.catspace.backend.dto.UserRegisterRequestDTO;
import com.catspace.backend.dto.UserResponseDTO;
import com.catspace.backend.model.User;
import com.catspace.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.lang.module.ResolutionException;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Autowired
    public UserServiceImpl(UserRepository userRepository)
    {
        this.userRepository=userRepository;
    }

    @Override
    @Transactional
    public UserResponseDTO registerUser(UserRegisterRequestDTO registrationDTO) {
       if(userRepository.findByUserName(registrationDTO.getUsername()).isPresent())
       {
           throw new IllegalArgumentException("UserName is already taken");
       }
       if(userRepository.findByEmail(registrationDTO.getEmail()).isPresent())
       {
           throw new IllegalArgumentException("Email is already registered");
       }

       User user =new User();
       user.setUserName(registrationDTO.getUsername());
       user.setEmail(registrationDTO.getEmail());
       user.setPassword(registrationDTO.getPassword());
       User savedUser = userRepository.save(user);
       return mapToResponseDTO(savedUser);

    }

    @Override
    @Transactional(readOnly = true)
    public UserResponseDTO getUserById(Long id) {
        User user =userRepository.findById(id)
                .orElseThrow(()->new ResolutionException("User not Exist"));
        return  mapToResponseDTO(user);
    }

    @Override
    public UserResponseDTO verifyCredentials(LoginRequestDTO loginRequest) {
        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new RuntimeException("Account with this email does not exist."));
        if (!user.getPassword().equals(loginRequest.getPassword())) {
            throw new RuntimeException("Incorrect password. Please try again.");
        }
        return mapToResponseDTO(user);
    }

    private UserResponseDTO mapToResponseDTO(User user)
    {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUserName());
        dto.setEmail(user.getEmail());
        dto.setProfilePictureUrl(user.getProfilePictureUrl());
        dto.setBio(user.getBio());
        dto.setCreatedAt(user.getCreatedAt());
        return dto;
    }
}
