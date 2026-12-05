package com.fundoo.notes.config;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : PasswordConfigTest
 * Description : Verifies PasswordConfig creates a working BCrypt encoder bean.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class PasswordConfigTest {

    // Ensures the config returns a non-null encoder instance.
    @Test
    void shouldCreatePasswordEncoderBean() {
        PasswordEncoder encoder = new PasswordConfig().passwordEncoder();
        assertNotNull(encoder);
    }

    // Confirms BCrypt is the configured encoder implementation.
    @Test
    void shouldReturnBCryptPasswordEncoderInstance() {
        PasswordEncoder encoder = new PasswordConfig().passwordEncoder();
        assertInstanceOf(BCryptPasswordEncoder.class, encoder);
    }

    /* Verifies encoding produces a hash different from raw input. */
    @Test
    void shouldEncodePasswordWithBCryptHash() {
        PasswordEncoder encoder = new PasswordConfig().passwordEncoder();
        String encoded = encoder.encode("Password123"); // inline: encode sample password
        assertNotEquals("Password123", encoded);
    }

    // Checks matching raw password validates against its hash.
    @Test
    void shouldMatchEncodedPasswordForSameRawValue() {
        PasswordEncoder encoder = new PasswordConfig().passwordEncoder();
        String encoded = encoder.encode("Secret@123");
        assertTrue(encoder.matches("Secret@123", encoded));
    }

    /* Ensures a wrong password does not match an existing hash. */
    @Test
    void shouldNotMatchEncodedPasswordForDifferentRawValue() {
        PasswordEncoder encoder = new PasswordConfig().passwordEncoder();
        String encoded = encoder.encode("CorrectPassword");
        assertFalse(encoder.matches("WrongPassword", encoded)); // inline: wrong password
    }
}