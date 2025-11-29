package com.example.tourapp.service.impl;

import com.example.tourapp.dto.UserRequestDTO;
import com.example.tourapp.dto.UserResponseDTO;
import com.example.tourapp.entity.User;
import com.example.tourapp.mapper.UserMapper;
import com.example.tourapp.repository.UserRepository;
import com.example.tourapp.security.JwtUtils;
import com.example.tourapp.service.AuthService;
import com.example.tourapp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final UserMapper mapper;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authManager;
    private final UserService userService;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public String login(String email, String password) {
        // authenticate (will throw if invalid)
        authManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));
        return jwtUtils.generateToken(email);
    }

    @Override
    public UserResponseDTO register(UserRequestDTO request) {
        return userService.register(request);
    }

    @Override
    public String loginWithGoogle(String email, String name) {
        // Production: verify Google's ID token. Here: find or create user and return JWT.
        User u = userRepository.findByEmail(email).orElse(null);
        if (u == null) {
            UserRequestDTO req = new UserRequestDTO();
            req.setEmail(email);
            // random strong password
            String randomPass = java.util.UUID.randomUUID().toString();
            req.setPassword(randomPass);
            req.setFirstname(name != null ? name.split(" ")[0] : "GoogleUser");
            req.setLastname(name != null ? name : "");
            UserResponseDTO created = userService.register(req);
            u = userRepository.findByEmail(email).orElseThrow();
        }
        return jwtUtils.generateToken(u.getEmail());
    }
}
