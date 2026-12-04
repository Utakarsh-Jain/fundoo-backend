package com.fundoo.notes.config;

/*
 * Class Name  : PasswordConfigTest
 * Description : Tests PasswordConfig behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PasswordConfigTest {

    private final PasswordConfig config = new PasswordConfig();

    // Verifies creates bcrypt password encoder bean.
    @Test
    void createsBCryptPasswordEncoderBean() {
        assertInstanceOf(BCryptPasswordEncoder.class, config.passwordEncoder());
    }

    // Verifies encodes and matches password.
    @Test
    void encodesAndMatchesPassword() {
        PasswordEncoder encoder = config.passwordEncoder();
        String encoded = encoder.encode("Secret123");
        assertTrue(encoder.matches("Secret123", encoded));
    }

    // Verifies rejects mismatched password.
    @Test
    void rejectsMismatchedPassword() {
        PasswordEncoder encoder = config.passwordEncoder();
        String encoded = encoder.encode("Secret123");
        assertFalse(encoder.matches("Wrong123", encoded));
    }

    // Verifies produces different hashes for same raw password.
    @Test
    void producesDifferentHashesForSameRawPassword() {
        PasswordEncoder encoder = config.passwordEncoder();
        assertNotEquals(encoder.encode("Secret123"), encoder.encode("Secret123"));
    }

    // Verifies has configuration and bean annotations.
    @Test
    void hasConfigurationAndBeanAnnotations() throws NoSuchMethodException {
        assertTrue(PasswordConfig.class.isAnnotationPresent(Configuration.class));
        assertTrue(PasswordConfig.class.getMethod("passwordEncoder").isAnnotationPresent(Bean.class));
    }
}

