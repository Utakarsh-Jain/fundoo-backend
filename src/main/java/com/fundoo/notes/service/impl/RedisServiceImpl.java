
package com.fundoo.notes.service.impl;

import com.fundoo.notes.service.RedisService;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

/*
 * Class Name  : RedisServiceImpl
 * Description : Implements Redis key-value storage operations.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */

@Service
public class RedisServiceImpl implements RedisService {

    private final RedisTemplate<String, Object> redisTemplate;

    // Initializes RedisServiceImpl dependencies.
    public RedisServiceImpl(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    // Handles save.
    @Override
    public void save(String key, Object value, Duration duration) {
        redisTemplate.opsForValue().set(key, value, duration);
    }

    // Handles get.
    @Override
    public Object get(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    // Handles delete.
    @Override
    public void delete(String key) {
        redisTemplate.delete(key);
    }

    // Handles exists.
    @Override
    public boolean exists(String key) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
    }

    // Handles set expiry.
    @Override
    public void setExpiry(String key, long timeout, TimeUnit unit) {
        redisTemplate.expire(key, timeout, unit);
    }
}

