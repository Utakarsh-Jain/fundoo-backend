package com.fundoo.notes.config;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.annotation.EnableJms;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : JmsConfigTest
 * Description : Verifies JMS config annotations and instantiation.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class JmsConfigTest {
    // Can be instantiated.
    @Test void shouldCreateConfig() { assertNotNull(new JmsConfig()); }
    /* Has @Configuration. */
    @Test void shouldHaveConfigurationAnnotation() { assertTrue(JmsConfig.class.isAnnotationPresent(Configuration.class)); }
    // Has @EnableJms.
    @Test void shouldHaveEnableJmsAnnotation() { assertTrue(JmsConfig.class.isAnnotationPresent(EnableJms.class)); }
    /* Correct package. */
    @Test void shouldBeInConfigPackage() { assertEquals("com.fundoo.notes.config", JmsConfig.class.getPackageName()); }
    // No declared methods.
    @Test void shouldNotDeclareMethods() { assertEquals(0, JmsConfig.class.getDeclaredMethods().length); } // inline: marker
}