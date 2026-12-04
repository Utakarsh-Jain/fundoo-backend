package com.fundoo.notes.dto.request;

/*
 * Class Name  : LoginRequestDtoTest
 * Description : Tests LoginRequestDto behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LoginRequestDtoTest {

    private static ValidatorFactory factory;
    private static Validator validator;

    @BeforeAll
    static void setUp() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void tearDown() {
        factory.close();
    }

    // Verifies accepts valid login request.
    @Test
    void acceptsValidLoginRequest() {
        LoginRequestDto dto = new LoginRequestDto();
        dto.setEmail("user@example.com");
        dto.setPassword("Password123");

        assertEquals("user@example.com", dto.getEmail());
        assertEquals("Password123", dto.getPassword());
        assertTrue(validator.validate(dto).isEmpty());
    }

    // Verifies rejects invalid email or blank password.
    @Test
    void rejectsInvalidEmailOrBlankPassword() {
        LoginRequestDto dto = new LoginRequestDto();
        dto.setEmail("bad-email");
        dto.setPassword("");

        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies rejects null email.
    @Test
    void rejectsNullEmail() {
        LoginRequestDto dto = new LoginRequestDto();
        dto.setEmail(null);
        dto.setPassword("Password123");
        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies rejects blank email.
    @Test
    void rejectsBlankEmail() {
        LoginRequestDto dto = new LoginRequestDto();
        dto.setEmail(" ");
        dto.setPassword("Password123");
        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies rejects null password.
    @Test
    void rejectsNullPassword() {
        LoginRequestDto dto = new LoginRequestDto();
        dto.setEmail("user@example.com");
        dto.setPassword(null);
        assertFalse(validator.validate(dto).isEmpty());
    }
}

