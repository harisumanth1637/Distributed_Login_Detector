package com.example.detector.service;

import com.example.detector.model.User;
import com.example.detector.repository.UserRepository;
import com.example.detector.util.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AuthServiceTest {

    private AuthService authService;
    private UserRepository userRepository;
    private JwtUtil jwtUtil;
    private LoginDetectionService detectionService;
    private PasswordEncoder passwordEncoder;

    @BeforeEach
    void setUp() {
        userRepository = mock(UserRepository.class);
        jwtUtil = mock(JwtUtil.class);
        detectionService = mock(LoginDetectionService.class);
        passwordEncoder = mock(PasswordEncoder.class);

        authService = new AuthService();
        authService.userRepository = userRepository;
        authService.jwtUtil = jwtUtil;
        authService.detectionService = detectionService;
        authService.encoder = passwordEncoder;
    }

    @Test
    void testLoginSuccess() {
        User user = User.builder().username("testuser").password("encodedpass").build();
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("rawpass", "encodedpass")).thenReturn(true);
        when(jwtUtil.generateToken("testuser")).thenReturn("jwt-token");

        var response = authService.login("testuser", "rawpass", "1.1.1.1");

        assertEquals("jwt-token", response.getToken());
        assertNotNull(response.getLoginTime());
        verify(detectionService, times(1)).detect("testuser", "1.1.1.1");
    }

    @Test
    void testLoginFailure() {
        when(userRepository.findByUsername("invalid")).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> authService.login("invalid", "any", "0.0.0.0"));
    }
}
