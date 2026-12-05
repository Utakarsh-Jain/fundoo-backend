package com.fundoo.notes.config;

import org.junit.jupiter.api.Test;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : CorsConfigTest
 * Description : Verifies CORS config creates a WebMvcConfigurer bean.
 * Author      : Utakarsh Jain
 * Date        : 25/11/2026
 */
class CorsConfigTest {
    // Ensures config instance can be created.
    @Test void shouldCreateConfig() { assertNotNull(new CorsConfig()); }
    /* Ensures corsConfigurer bean is not null. */
    @Test void shouldCreateCorsConfigurerBean() { assertNotNull(new CorsConfig().corsConfigurer()); }
    // Confirms bean is a WebMvcConfigurer.
    @Test void shouldReturnWebMvcConfigurer() { assertInstanceOf(WebMvcConfigurer.class, new CorsConfig().corsConfigurer()); }
    /* Confirms class is in config package. */
    @Test void shouldBeInConfigPackage() { assertEquals("com.fundoo.notes.config", CorsConfig.class.getPackageName()); }
    // Ensures corsConfigurer method exists.
    @Test void shouldDeclareCorsConfigurerMethod() throws Exception { assertNotNull(CorsConfig.class.getDeclaredMethod("corsConfigurer")); } // inline: bean method
}