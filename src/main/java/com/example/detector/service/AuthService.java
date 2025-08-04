package com.example.detector.service;

import com.example.detector.model.*;
import com.example.detector.repository.UserRepository;
import com.example.detector.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private LoginDetectionService detectionService;

    @Autowired
    private PasswordEncoder encoder;

    public LoginResponse login(String username, String password, String ip) {
        Optional<User> optionalUser = userRepository.findByUsername(username);
        if (optionalUser.isEmpty()) {
            throw new RuntimeException("Invalid credentials");
        }

        User user = optionalUser.get();
        if (!encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        detectionService.detect(username, ip);
        String token = jwtUtil.generateToken(username);
        return new LoginResponse(token, LocalDateTime.now().toString());
    }
}
