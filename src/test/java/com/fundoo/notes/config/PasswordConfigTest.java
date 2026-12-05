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
    // Ensures encoder bean is created.
    @Test void shouldCreatePasswordEncoderBean() { assertNotNull(new PasswordConfig().passwordEncoder()); }
    /* Confirms BCrypt implementation. */
    @Test void shouldReturnBCryptPasswordEncoderInstance() { assertInstanceOf(BCryptPasswordEncoder.class, new PasswordConfig().passwordEncoder()); }
    // Encoded value differs from raw.
    @Test void shouldEncodePassword() { PasswordEncoder e=new PasswordConfig().passwordEncoder(); assertNotEquals("Password123", e.encode("Password123")); }
    /* Matches correct raw password. */
    @Test void shouldMatchEncodedPassword() { PasswordEncoder e=new PasswordConfig().passwordEncoder(); String h=e.encode("Secret@123"); assertTrue(e.matches("Secret@123", h)); }
    // Rejects wrong password.
    @Test void shouldNotMatchWrongPassword() { PasswordEncoder e=new PasswordConfig().passwordEncoder(); String h=e.encode("Correct"); assertFalse(e.matches("Wrong", h)); } // inline: wrong
}