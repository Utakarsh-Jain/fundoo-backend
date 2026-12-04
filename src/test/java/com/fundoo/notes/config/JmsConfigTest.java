package com.fundoo.notes.config;

/*
 * Class Name  : JmsConfigTest
 * Description : Tests JmsConfig behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.annotation.EnableJms;

import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JmsConfigTest {

    // Verifies has configuration annotation.
    @Test
    void hasConfigurationAnnotation() {
        assertTrue(JmsConfig.class.isAnnotationPresent(Configuration.class));
    }

    // Verifies has enable jms annotation.
    @Test
    void hasEnableJmsAnnotation() {
        assertTrue(JmsConfig.class.isAnnotationPresent(EnableJms.class));
    }

    // Verifies instantiates cleanly.
    @Test
    void instantiatesCleanly() {
        assertNotNull(new JmsConfig());
    }

    // Verifies is non final for spring cglib proxy.
    @Test
    void isNonFinalForSpringCglibProxy() {
        assertFalse(Modifier.isFinal(JmsConfig.class.getModifiers()));
    }

    // Verifies resides in config package.
    @Test
    void residesInConfigPackage() {
        assertEquals("com.fundoo.notes.config", JmsConfig.class.getPackageName());
    }
}

