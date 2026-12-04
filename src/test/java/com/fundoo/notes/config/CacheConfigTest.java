package com.fundoo.notes.config;

/*
 * Class Name  : CacheConfigTest
 * Description : Tests CacheConfig behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Configuration;

import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CacheConfigTest {

    // Verifies has configuration annotation.
    @Test
    void hasConfigurationAnnotation() {
        assertTrue(CacheConfig.class.isAnnotationPresent(Configuration.class));
    }

    // Verifies has enable caching annotation.
    @Test
    void hasEnableCachingAnnotation() {
        assertTrue(CacheConfig.class.isAnnotationPresent(EnableCaching.class));
    }

    // Verifies instantiates cleanly.
    @Test
    void instantiatesCleanly() {
        assertNotNull(new CacheConfig());
    }

    // Verifies is non final for spring cglib proxy.
    @Test
    void isNonFinalForSpringCglibProxy() {
        assertFalse(Modifier.isFinal(CacheConfig.class.getModifiers()));
    }

    // Verifies resides in config package.
    @Test
    void residesInConfigPackage() {
        assertEquals("com.fundoo.notes.config", CacheConfig.class.getPackageName());
    }
}

