package com.fundoo.notes.config;

/*
 * Class Name  : ObjectMapperConfigTest
 * Description : Tests ObjectMapperConfig behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ObjectMapperConfigTest {

    private final ObjectMapperConfig config = new ObjectMapperConfig();

    // Verifies creates non null object mapper.
    @Test
    void createsNonNullObjectMapper() {
        assertNotNull(config.objectMapper());
    }

    // Verifies serializes map to json.
    @Test
    void serializesMapToJson() throws Exception {
        ObjectMapper mapper = config.objectMapper();
        assertEquals("{\"key\":\"value\"}", mapper.writeValueAsString(Map.of("key", "value")));
    }

    // Verifies deserializes json to map.
    @Test
    void deserializesJsonToMap() throws Exception {
        ObjectMapper mapper = config.objectMapper();
        Map<?, ?> result = mapper.readValue("{\"name\":\"Fundoo\"}", Map.class);
        assertEquals("Fundoo", result.get("name"));
    }

    // Verifies returns distinct instances per call.
    @Test
    void returnsDistinctInstancesPerCall() {
        assertNotSame(config.objectMapper(), config.objectMapper());
    }

    // Verifies has configuration and bean annotations.
    @Test
    void hasConfigurationAndBeanAnnotations() throws NoSuchMethodException {
        assertTrue(ObjectMapperConfig.class.isAnnotationPresent(Configuration.class));
        assertTrue(ObjectMapperConfig.class.getMethod("objectMapper").isAnnotationPresent(Bean.class));
    }
}

