package com.catspace.backend.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserResponseDTO {
    private Long id;
    private  String email;
    private String username;
    private String profilePictureUrl;
    private String bio;
    private LocalDateTime createdAt;

}
