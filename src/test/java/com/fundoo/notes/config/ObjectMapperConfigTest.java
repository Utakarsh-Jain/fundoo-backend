package com.fundoo.notes.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : ObjectMapperConfigTest
 * Description : Verifies ObjectMapper bean configuration and usability.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class ObjectMapperConfigTest {

    // Ensures the config creates a non-null ObjectMapper bean.
    @Test
    void shouldCreateObjectMapperBean() {
        ObjectMapper mapper = new ObjectMapperConfig().objectMapper();
        assertNotNull(mapper);
    }

    // Confirms the bean is the Jackson ObjectMapper type.
    @Test
    void shouldReturnJacksonObjectMapperInstance() {
        Object result = new ObjectMapperConfig().objectMapper();
        assertInstanceOf(ObjectMapper.class, result);
    }

    /* Verifies the mapper can serialize a simple map payload. */
    @Test
    void shouldSerializeSimpleMap() throws Exception {
        ObjectMapper mapper = new ObjectMapperConfig().objectMapper();
        String json = mapper.writeValueAsString(java.util.Map.of("k", "v")); // inline: sample payload
        assertTrue(json.contains("\"k\""));
    }

    // Confirms the config class is annotated for Spring.
    @Test
    void shouldHaveConfigurationAnnotation() {
        assertTrue(ObjectMapperConfig.class.isAnnotationPresent(Configuration.class));
    }

    /* Ensures the objectMapper method is exposed as a Spring bean. */
    @Test
    void shouldExposeObjectMapperAsBeanMethod() throws Exception {
        assertNotNull(ObjectMapperConfig.class.getMethod("objectMapper").getAnnotation(Bean.class));
    }
}