package com.fundoo.notes.config;

import org.junit.jupiter.api.Test;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Configuration;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : CacheConfigTest
 * Description : Verifies cache config annotations are present.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class CacheConfigTest {
    // Ensures config can be instantiated.
    @Test void shouldCreateConfig() { assertNotNull(new CacheConfig()); }
    /* Verifies @Configuration annotation. */
    @Test void shouldHaveConfigurationAnnotation() { assertTrue(CacheConfig.class.isAnnotationPresent(Configuration.class)); }
    // Verifies @EnableCaching annotation.
    @Test void shouldHaveEnableCachingAnnotation() { assertTrue(CacheConfig.class.isAnnotationPresent(EnableCaching.class)); }
    /* Confirms package name. */
    @Test void shouldBeInConfigPackage() { assertEquals("com.fundoo.notes.config", CacheConfig.class.getPackageName()); }
    // Ensures no declared methods (marker config).
    @Test void shouldNotDeclareMethods() { assertEquals(0, CacheConfig.class.getDeclaredMethods().length); } // inline: marker
}