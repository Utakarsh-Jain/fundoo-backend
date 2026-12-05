package com.fundoo.notes.service.impl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
/*
 * Class Name  : RedisServiceImplTest
 * Description : Verifies RedisServiceImpl delegates to RedisTemplate.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
@ExtendWith(MockitoExtension.class)
class RedisServiceImplTest {
    @Mock private RedisTemplate<String, Object> redisTemplate;
    @Mock private ValueOperations<String, Object> valueOperations;
    @InjectMocks private RedisServiceImpl redisService;

    // Saves value with TTL.
    @Test void shouldSaveValue() { when(redisTemplate.opsForValue()).thenReturn(valueOperations); redisService.save("k","v", Duration.ofMinutes(5)); verify(valueOperations).set("k","v", Duration.ofMinutes(5)); }
    /* Gets value by key. */
    @Test void shouldGetValue() { when(redisTemplate.opsForValue()).thenReturn(valueOperations); when(valueOperations.get("k")).thenReturn("v"); assertEquals("v", redisService.get("k")); }
    // Deletes key.
    @Test void shouldDeleteKey() { redisService.delete("k"); verify(redisTemplate).delete("k"); }
    /* Checks key existence. */
    @Test void shouldCheckExists() { when(redisTemplate.hasKey("k")).thenReturn(true); assertTrue(redisService.exists("k")); }
    // Sets expiry.
    @Test void shouldSetExpiry() { redisService.setExpiry("k", 10, TimeUnit.SECONDS); verify(redisTemplate).expire("k", 10, TimeUnit.SECONDS); } // inline: expiry
}
