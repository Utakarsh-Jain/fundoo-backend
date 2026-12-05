package com.fundoo.notes.config;

import org.junit.jupiter.api.Test;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/*
 * Class Name  : RedisConfigTest
 * Description : Verifies RedisTemplate bean wiring and serializers.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class RedisConfigTest {
    // Creates template instance.
    @Test void shouldCreateRedisTemplate() { RedisConnectionFactory f=mock(RedisConnectionFactory.class); assertNotNull(new RedisConfig().redisTemplate(f)); }
    /* Uses provided connection factory. */
    @Test void shouldSetConnectionFactory() { RedisConnectionFactory f=mock(RedisConnectionFactory.class); RedisTemplate<String,Object> t=new RedisConfig().redisTemplate(f); assertSame(f, t.getConnectionFactory()); }
    // Uses string key serializer.
    @Test void shouldUseStringSerializerForKeys() { RedisTemplate<String,Object> t=new RedisConfig().redisTemplate(mock(RedisConnectionFactory.class)); assertInstanceOf(StringRedisSerializer.class, t.getKeySerializer()); }
    /* Uses string hash key serializer. */
    @Test void shouldUseStringSerializerForHashKeys() { RedisTemplate<String,Object> t=new RedisConfig().redisTemplate(mock(RedisConnectionFactory.class)); assertInstanceOf(StringRedisSerializer.class, t.getHashKeySerializer()); }
    // Value serializers should be configured.
    @Test void shouldConfigureValueSerializers() { RedisTemplate<String,Object> t=new RedisConfig().redisTemplate(mock(RedisConnectionFactory.class)); assertNotNull(t.getValueSerializer()); assertNotNull(t.getHashValueSerializer()); } // inline: values
}