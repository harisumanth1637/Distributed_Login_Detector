package com.example.detector.controller;

import com.example.detector.model.LoginRequest;
import com.example.detector.model.LoginResponse;
import com.example.detector.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request, @RequestHeader(value = "X-Forwarded-For", required = false) String ip) {
        return authService.login(request.getUsername(), request.getPassword(), ip);
    }
}
