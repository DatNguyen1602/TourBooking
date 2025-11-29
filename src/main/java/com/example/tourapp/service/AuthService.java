package com.example.tourapp.service;

import com.example.tourapp.dto.UserRequestDTO;
import com.example.tourapp.dto.UserResponseDTO;

public interface AuthService {
    String login(String email, String password);
    UserResponseDTO register(UserRequestDTO request);
    String loginWithGoogle(String email, String name);
}
