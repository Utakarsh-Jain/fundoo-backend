package com.fundoo.notes.config;

/*
 * Class Name  : RedisConfigTest
 * Description : Tests RedisConfig behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

class RedisConfigTest {

    private final RedisConfig config = new RedisConfig();

    // Verifies sets connection factory on redis template.
    @Test
    void setsConnectionFactoryOnRedisTemplate() {
        RedisConnectionFactory connectionFactory = mock(RedisConnectionFactory.class);
        RedisTemplate<String, Object> template = config.redisTemplate(connectionFactory);
        assertNotNull(template);
        assertSame(connectionFactory, template.getConnectionFactory());
    }

    // Verifies configures string key and hash key serializers.
    @Test
    void configuresStringKeyAndHashKeySerializers() {
        RedisTemplate<String, Object> template = config.redisTemplate(mock(RedisConnectionFactory.class));
        assertInstanceOf(StringRedisSerializer.class, template.getKeySerializer());
        assertInstanceOf(StringRedisSerializer.class, template.getHashKeySerializer());
    }

    // Verifies configures json value and hash value serializers.
    @Test
    void configuresJsonValueAndHashValueSerializers() {
        RedisTemplate<String, Object> template = config.redisTemplate(mock(RedisConnectionFactory.class));
        assertInstanceOf(GenericJacksonJsonRedisSerializer.class, template.getValueSerializer());
        assertInstanceOf(GenericJacksonJsonRedisSerializer.class, template.getHashValueSerializer());
    }

    // Verifies has configuration annotation.
    @Test
    void hasConfigurationAnnotation() {
        assertTrue(RedisConfig.class.isAnnotationPresent(Configuration.class));
    }

    // Verifies declares redis template bean method.
    @Test
    void declaresRedisTemplateBeanMethod() throws NoSuchMethodException {
        assertTrue(RedisConfig.class.getMethod("redisTemplate", RedisConnectionFactory.class).isAnnotationPresent(Bean.class));
    }
}

