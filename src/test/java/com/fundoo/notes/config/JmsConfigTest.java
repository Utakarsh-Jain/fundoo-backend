package com.fundoo.notes.config;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.annotation.EnableJms;

import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : JmsConfigTest
 * Description : Verifies JMS configuration metadata required for listeners.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class JmsConfigTest {

    // Ensures the config class can be instantiated.
    @Test
    void shouldCreateJmsConfigInstance() {
        JmsConfig config = new JmsConfig();
        assertNotNull(config);
    }

    // Confirms Spring @Configuration annotation is present.
    @Test
    void shouldHaveConfigurationAnnotation() {
        assertTrue(JmsConfig.class.isAnnotationPresent(Configuration.class));
    }

    /* Verifies JMS listener support is enabled on the config. */
    @Test
    void shouldHaveEnableJmsAnnotation() {
        assertTrue(JmsConfig.class.isAnnotationPresent(EnableJms.class));
    }

    // Checks the config is in the expected package.
    @Test
    void shouldBeInConfigPackage() {
        assertEquals("com.fundoo.notes.config", JmsConfig.class.getPackageName());
    }

    /* Ensures the class has no unexpected declared methods. */
    @Test
    void shouldNotDeclareAnyMethods() {
        assertEquals(0, JmsConfig.class.getDeclaredMethods().length); // inline: marker config
    }
}