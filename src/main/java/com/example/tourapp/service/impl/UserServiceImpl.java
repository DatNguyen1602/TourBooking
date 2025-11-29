package com.example.tourapp.service.impl;

import com.example.tourapp.config.ResourceNotFoundException;
import com.example.tourapp.dto.UserRequestDTO;
import com.example.tourapp.dto.UserResponseDTO;
import com.example.tourapp.entity.User;
import com.example.tourapp.mapper.UserMapper;
import com.example.tourapp.repository.UserRepository;
import com.example.tourapp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper mapper;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public UserResponseDTO register(UserRequestDTO request) {
        User u = mapper.toEntity(request);
        u.setPassword(encoder.encode(request.getPassword()));
        if (u.getRole() == null) u.setRole("USER");
        userRepository.save(u);
        return mapper.toResponse(u);
    }

    @Override
    public UserResponseDTO getById(Long id) {
        User u = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
        return mapper.toResponse(u);
    }

    @Override
    public List<UserResponseDTO> findAll() {
        return userRepository.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    public UserResponseDTO update(Long id, UserRequestDTO request) {
        User u = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
        // update fields (avoid overwriting password if null)
        u.setEmail(request.getEmail());
        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            u.setPassword(encoder.encode(request.getPassword()));
        }
        u.setFirstname(request.getFirstname());
        u.setLastname(request.getLastname());
        u.setPhone(request.getPhone());
        userRepository.save(u);
        return mapper.toResponse(u);
    }

    @Override
    public void delete(Long id) {
        User u = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
        userRepository.delete(u);
    }
}
