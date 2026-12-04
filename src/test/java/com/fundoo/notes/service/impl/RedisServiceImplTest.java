package com.fundoo.notes.service.impl;

/*
 * Class Name  : RedisServiceImplTest
 * Description : Tests RedisServiceImpl behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RedisServiceImplTest {

    @Mock
    private RedisTemplate<String, Object> redisTemplate;

    @Mock
    private ValueOperations<String, Object> valueOperations;

    private RedisServiceImpl redisService;

    @BeforeEach
    void setUp() {
        redisService = new RedisServiceImpl(redisTemplate);
    }

    // Verifies saves key with duration.
    @Test
    void savesKeyWithDuration() {
        when(redisTemplate.opsForValue()).thenReturn(valueOperations);
        Duration ttl = Duration.ofMinutes(5);

        redisService.save("k1", "v1", ttl);

        verify(valueOperations).set("k1", "v1", ttl);
    }

    // Verifies gets value by key.
    @Test
    void getsValueByKey() {
        when(redisTemplate.opsForValue()).thenReturn(valueOperations);
        when(valueOperations.get("k1")).thenReturn("v1");

        assertEquals("v1", redisService.get("k1"));
    }

    // Verifies deletes key.
    @Test
    void deletesKey() {
        redisService.delete("k1");

        verify(redisTemplate).delete("k1");
    }

    // Verifies checks key existence.
    @Test
    void checksKeyExistence() {
        when(redisTemplate.hasKey("present")).thenReturn(Boolean.TRUE);
        when(redisTemplate.hasKey("absent")).thenReturn(Boolean.FALSE);
        when(redisTemplate.hasKey("nullResult")).thenReturn(null);

        assertTrue(redisService.exists("present"));
        assertFalse(redisService.exists("absent"));
        assertFalse(redisService.exists("nullResult"));
    }

    // Verifies sets key expiry.
    @Test
    void setsKeyExpiry() {
        redisService.setExpiry("k1", 60L, TimeUnit.SECONDS);

        verify(redisTemplate).expire("k1", 60L, TimeUnit.SECONDS);
    }
}

