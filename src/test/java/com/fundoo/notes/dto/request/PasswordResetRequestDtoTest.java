package com.fundoo.notes.dto.request;

/*
 * Class Name  : PasswordResetRequestDtoTest
 * Description : Tests PasswordResetRequestDto behavior and contracts.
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

class PasswordResetRequestDtoTest {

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

    // Verifies accepts valid password reset request.
    @Test
    void acceptsValidPasswordResetRequest() {
        PasswordResetRequestDto dto = new PasswordResetRequestDto();
        dto.setToken("reset-token");
        dto.setNewPassword("Secret123");

        assertEquals("reset-token", dto.getToken());
        assertEquals("Secret123", dto.getNewPassword());
        assertTrue(validator.validate(dto).isEmpty());
    }

    // Verifies rejects blank token or short password.
    @Test
    void rejectsBlankTokenOrShortPassword() {
        PasswordResetRequestDto dto = new PasswordResetRequestDto();
        dto.setToken(" ");
        dto.setNewPassword("123");

        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies rejects null token.
    @Test
    void rejectsNullToken() {
        PasswordResetRequestDto dto = new PasswordResetRequestDto();
        dto.setToken(null);
        dto.setNewPassword("Secret123");
        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies rejects blank password.
    @Test
    void rejectsBlankPassword() {
        PasswordResetRequestDto dto = new PasswordResetRequestDto();
        dto.setToken("reset-token");
        dto.setNewPassword("      ");
        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies accepts password with exact minimum length.
    @Test
    void acceptsPasswordWithExactMinimumLength() {
        PasswordResetRequestDto dto = new PasswordResetRequestDto();
        dto.setToken("reset-token");
        dto.setNewPassword("123456");
        assertTrue(validator.validate(dto).isEmpty());
    }
}

