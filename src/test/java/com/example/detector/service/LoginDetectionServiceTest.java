package com.example.detector.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;

import static org.mockito.Mockito.*;

public class LoginDetectionServiceTest {

    private RedisTemplate<String, String> redisTemplate;
    private ValueOperations<String, String> valueOperations;
    private LoginDetectionService detectionService;

    @BeforeEach
    void setup() {
        redisTemplate = mock(RedisTemplate.class);
        valueOperations = mock(ValueOperations.class);
        when(redisTemplate.opsForValue()).thenReturn(valueOperations);

        detectionService = new LoginDetectionService();
        detectionService.redisTemplate = redisTemplate;
    }

    @Test
    void testDetectSuspiciousLogin() {
        when(valueOperations.get("testuser")).thenReturn("1.1.1.1");

        detectionService.detect("testuser", "2.2.2.2");

        verify(valueOperations).get("testuser");
        verify(valueOperations).set("testuser", "2.2.2.2");
    }

    @Test
    void testDetectSameIPLogin() {
        when(valueOperations.get("testuser")).thenReturn("1.1.1.1");

        detectionService.detect("testuser", "1.1.1.1");

        verify(valueOperations).get("testuser");
        verify(valueOperations).set("testuser", "1.1.1.1");
    }
}
