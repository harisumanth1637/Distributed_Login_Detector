package com.example.detector.controller;

import com.example.detector.model.LoginRequest;
import com.example.detector.model.LoginResponse;
import com.example.detector.service.AuthService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.anyString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

public class AuthControllerTest {

    @Test
    void testLoginEndpoint() throws Exception {
        AuthService authService = Mockito.mock(AuthService.class);
        AuthController controller = new AuthController();
        controller.authService = authService;

        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        Mockito.when(authService.login(anyString(), anyString(), anyString()))
                .thenReturn(new LoginResponse("jwt-token", "2025-08-01T10:00:00"));

        String json = "{\"username\":\"admin\",\"password\":\"admin123\"}";

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("jwt-token"));
    }
}
