package com.fundoo.notes.config;

import org.junit.jupiter.api.Test;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/*
 * Class Name  : RedisConfigTest
 * Description : Verifies RedisTemplate bean is configured with expected serializers.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class RedisConfigTest {

    // Ensures a RedisTemplate instance is created.
    @Test
    void shouldCreateRedisTemplate() {
        RedisConnectionFactory factory = mock(RedisConnectionFactory.class);
        RedisTemplate<String, Object> template = new RedisConfig().redisTemplate(factory);
        assertNotNull(template);
    }

    // Confirms the provided connection factory is attached.
    @Test
    void shouldSetConnectionFactory() {
        RedisConnectionFactory factory = mock(RedisConnectionFactory.class);
        RedisTemplate<String, Object> template = new RedisConfig().redisTemplate(factory);
        assertSame(factory, template.getConnectionFactory());
    }

    /* Verifies string serializer is used for keys. */
    @Test
    void shouldUseStringSerializerForKeys() {
        RedisConnectionFactory factory = mock(RedisConnectionFactory.class);
        RedisTemplate<String, Object> template = new RedisConfig().redisTemplate(factory);
        assertInstanceOf(StringRedisSerializer.class, template.getKeySerializer());
    }

    // Verifies string serializer is used for hash keys.
    @Test
    void shouldUseStringSerializerForHashKeys() {
        RedisConnectionFactory factory = mock(RedisConnectionFactory.class);
        RedisTemplate<String, Object> template = new RedisConfig().redisTemplate(factory);
        assertInstanceOf(StringRedisSerializer.class, template.getHashKeySerializer()); // inline: hash key
    }

    /* Ensures value serializers are configured (not null). */
    @Test
    void shouldConfigureValueSerializers() {
        RedisConnectionFactory factory = mock(RedisConnectionFactory.class);
        RedisTemplate<String, Object> template = new RedisConfig().redisTemplate(factory);
        assertNotNull(template.getValueSerializer());
        assertNotNull(template.getHashValueSerializer());
    }
}