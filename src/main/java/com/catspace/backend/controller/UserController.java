package com.catspace.backend.controller;

import com.catspace.backend.dto.LoginRequestDTO;
import com.catspace.backend.dto.UserRegisterRequestDTO;
import com.catspace.backend.dto.UserResponseDTO;
import com.catspace.backend.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService)
    {
        this.userService= userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> registerAccount(
            @Valid @RequestBody UserRegisterRequestDTO registerRequestDTO
            ){

        UserResponseDTO registerUser= userService.registerUser(registerRequestDTO);
        return new ResponseEntity<>(registerUser, HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUserProfile(@PathVariable Long id)
    {
        UserResponseDTO userResponse = userService.getUserById(id);
        return ResponseEntity.ok(userResponse);
    }
    @PostMapping("/login")
    public ResponseEntity<?> LoginUser(@Valid @RequestBody LoginRequestDTO loginRequestDTO)
    {
        try {

            UserResponseDTO authenticatedUser = userService.verifyCredentials(loginRequestDTO);
            return ResponseEntity.ok(authenticatedUser);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }

    }



}
