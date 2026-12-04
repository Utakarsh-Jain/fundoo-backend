package com.fundoo.notes.config;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/*
 * Class Name  : CorsConfigTest
 * Description : Component for CorsConfigTest.
 * Package     : com.fundoo.notes.config
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */


class CorsConfigTest {

    private static class ExposedCorsRegistry extends CorsRegistry {
        // Returns the configs.
        Map<String, CorsConfiguration> getConfigs() {
            return super.getCorsConfigurations();
        }
    }

    // Returns the registeredcors.
    private CorsConfiguration getRegisteredCors() {
        CorsConfig config = new CorsConfig();
        WebMvcConfigurer configurer = config.corsConfigurer();
        ExposedCorsRegistry registry = new ExposedCorsRegistry();
        configurer.addCorsMappings(registry);
        return registry.getConfigs().get("/**");
    }

    // Verifies registers wildcard path mapping and frontend origin.
    @Test
    void registersWildcardPathMappingAndFrontendOrigin() {
        CorsConfiguration cors = getRegisteredCors();
        // Performs the assertNotNull operation.
        assertNotNull(cors);
        assertEquals(List.of("http://localhost:5173"), cors.getAllowedOrigins());
    }

    // Verifies allows expected http methods.
    @Test
    void allowsExpectedHttpMethods() {
        CorsConfiguration cors = getRegisteredCors();
        assertTrue(cors.getAllowedMethods().containsAll(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")));
    }

    // Verifies allows all headers and exposes authorization header.
    @Test
    void allowsAllHeadersAndExposesAuthorizationHeader() {
        CorsConfiguration cors = getRegisteredCors();
        assertEquals(List.of("*"), cors.getAllowedHeaders());
        assertEquals(List.of("Authorization"), cors.getExposedHeaders());
    }

    // Verifies has configuration annotation.
    @Test
    void hasConfigurationAnnotation() {
        assertTrue(CorsConfig.class.isAnnotationPresent(Configuration.class));
    }

    // Verifies declares cors configurer bean method.
    @Test
    void declaresCorsConfigurerBeanMethod() throws NoSuchMethodException {
        assertTrue(CorsConfig.class.getMethod("corsConfigurer").isAnnotationPresent(Bean.class));
    }
}
