package com.example.tourapp.service;

import com.example.tourapp.dto.UserRequestDTO;
import com.example.tourapp.dto.UserResponseDTO;

import java.util.List;

public interface UserService {
    UserResponseDTO register(UserRequestDTO request);
    UserResponseDTO getById(Long id);
    List<UserResponseDTO> findAll();
    UserResponseDTO update(Long id, UserRequestDTO request);
    void delete(Long id);
}
