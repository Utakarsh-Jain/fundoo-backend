package com.fundoo.notes.config;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : PasswordConfigTest
 * Description : Verifies that PasswordConfig exposes a working
 *               BCrypt PasswordEncoder bean for the application.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class PasswordConfigTest {

    private PasswordConfig passwordConfig;

    // Creates a fresh config instance before each test case.
    @BeforeEach
    void setUp() {
        passwordConfig = new PasswordConfig();
    }

    /* 
     * Ensures the config returns a non-null encoder bean so
     * Spring components depending on it can be initialized.
     */
    @Test
    void shouldCreatePasswordEncoderBean() {
        PasswordEncoder encoder = passwordConfig.passwordEncoder(); // inline: fetch bean instance

        assertNotNull(encoder);
    }

    // Confirms the configured bean uses BCrypt as the hashing algorithm.
    @Test
    void shouldReturnBCryptPasswordEncoderInstance() {
        PasswordEncoder encoder = passwordConfig.passwordEncoder();

        assertInstanceOf(BCryptPasswordEncoder.class, encoder);
    }

    /* 
     * Verifies that encoding a raw password produces a hash that
     * is different from the original plain-text value.
     */
    @Test
    void shouldEncodePasswordWithBCryptHash() {
        PasswordEncoder encoder = passwordConfig.passwordEncoder();
        String rawPassword = "Password123"; // sample input for hashing

        String encoded = encoder.encode(rawPassword);

        assertNotNull(encoded);
        assertNotEquals(rawPassword, encoded);
    }

    // Checks that the encoder can validate a matching raw password.
    @Test
    void shouldMatchEncodedPasswordForSameRawValue() {
        PasswordEncoder encoder = passwordConfig.passwordEncoder();
        String rawPassword = "Secret@123";

        String encoded = encoder.encode(rawPassword);

        assertTrue(encoder.matches(rawPassword, encoded));
    }

    /*
     * Ensures a different password does not match an existing hash,
     * which protects against incorrect authentication.
     */
    @Test
    void shouldNotMatchEncodedPasswordForDifferentRawValue() {
        PasswordEncoder encoder = passwordConfig.passwordEncoder();
        String encoded = encoder.encode("CorrectPassword");

        boolean matches = encoder.matches("WrongPassword", encoded); // inline: compare wrong input

        assertFalse(matches);
    }
}
