package com.example.detector.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class LoginDetectionService {

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    public void detect(String username, String currentIp) {
        String lastIp = redisTemplate.opsForValue().get(username);
        if (lastIp != null && !lastIp.equals(currentIp)) {
            System.out.println("⚠️ Suspicious login detected for user " + username + " from IP " + currentIp);
        }
        redisTemplate.opsForValue().set(username, currentIp);
    }
}
