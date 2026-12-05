package com.fundoo.notes.config;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : ObjectMapperConfigTest
 * Description : Verifies ObjectMapper bean creation and basic serialization.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class ObjectMapperConfigTest {
    // Creates non-null mapper.
    @Test void shouldCreateObjectMapper() { assertNotNull(new ObjectMapperConfig().objectMapper()); }
    /* Returns ObjectMapper type. */
    @Test void shouldReturnObjectMapperType() { assertInstanceOf(ObjectMapper.class, new ObjectMapperConfig().objectMapper()); }
    // Serializes a simple value.
    @Test void shouldSerializeSimpleMap() throws Exception { String json=new ObjectMapperConfig().objectMapper().writeValueAsString(java.util.Map.of("k","v")); assertTrue(json.contains("k")); }
    /* Has bean method. */
    @Test void shouldDeclareObjectMapperMethod() throws Exception { assertNotNull(ObjectMapperConfig.class.getDeclaredMethod("objectMapper")); }
    // Package check.
    @Test void shouldBeInConfigPackage() { assertEquals("com.fundoo.notes.config", ObjectMapperConfig.class.getPackageName()); } // inline
}