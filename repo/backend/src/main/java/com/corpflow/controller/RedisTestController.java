package com.corpflow.controller;

import com.corpflow.common.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/api/test/redis")
@RequiredArgsConstructor
public class RedisTestController {

    private final StringRedisTemplate redisTemplate;

    @GetMapping("/ping")
    public Result<String> ping() {
        try {
            redisTemplate.opsForValue().set("redis:test:ping", "pong", 1, TimeUnit.MINUTES);
            String value = redisTemplate.opsForValue().get("redis:test:ping");
            return Result.success("Redis connection successful! Value: " + value);
        } catch (Exception e) {
            return Result.error("Redis connection failed: " + e.getMessage());
        }
    }

    @GetMapping("/stats")
    public Result<String> stats() {
        try {
            Long dbSize = redisTemplate.getRequiredConnectionFactory().getConnection().serverCommands().dbSize();
            return Result.success("Redis DB Size: " + dbSize + " keys");
        } catch (Exception e) {
            return Result.error("Failed to get stats: " + e.getMessage());
        }
    }
}
