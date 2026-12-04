package com.fundoo.notes;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/*
 * Class Name  : PasswordHashGeneratorTest
 * Description : Generates a BCrypt hash for resetting
 *               a test user's password.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class PasswordHashGeneratorTest {

    // Verifies generate password hash.
    @Test
    void generatePasswordHash() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String hash = encoder.encode("Fundoo@123");

        assertNotNull(hash);
        assertTrue(hash.startsWith("$2"));
    }

    // Verifies matches original password.
    @Test
    void matchesOriginalPassword() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String hash = encoder.encode("Fundoo@123");

        assertTrue(encoder.matches("Fundoo@123", hash));
    }

    // Verifies rejects wrong password.
    @Test
    void rejectsWrongPassword() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String hash = encoder.encode("Fundoo@123");

        assertFalse(encoder.matches("Wrong@123", hash));
    }

    // Verifies generates different salted hashes for same input.
    @Test
    void generatesDifferentSaltedHashesForSameInput() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String hash1 = encoder.encode("Fundoo@123");
        String hash2 = encoder.encode("Fundoo@123");

        assertNotEquals(hash1, hash2);
    }

    // Verifies encodes passwords with special characters.
    @Test
    void encodesPasswordsWithSpecialCharacters() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String hash = encoder.encode("P@ss!#1234$%");

        assertTrue(encoder.matches("P@ss!#1234$%", hash));
    }
}