package com.fundoo.notes.dto.request;

/*
 * Class Name  : VerifyEmailRequestDtoTest
 * Description : Tests VerifyEmailRequestDto behavior and contracts.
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

class VerifyEmailRequestDtoTest {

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

    // Verifies accepts valid verification token.
    @Test
    void acceptsValidVerificationToken() {
        VerifyEmailRequestDto dto = new VerifyEmailRequestDto();
        dto.setToken("verify-123");

        assertEquals("verify-123", dto.getToken());
        assertTrue(validator.validate(dto).isEmpty());
    }

    // Verifies rejects blank verification token.
    @Test
    void rejectsBlankVerificationToken() {
        VerifyEmailRequestDto dto = new VerifyEmailRequestDto();
        dto.setToken("  ");

        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies rejects null verification token.
    @Test
    void rejectsNullVerificationToken() {
        VerifyEmailRequestDto dto = new VerifyEmailRequestDto();
        dto.setToken(null);
        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies rejects empty verification token.
    @Test
    void rejectsEmptyVerificationToken() {
        VerifyEmailRequestDto dto = new VerifyEmailRequestDto();
        dto.setToken("");
        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies updates token via setter.
    @Test
    void updatesTokenViaSetter() {
        VerifyEmailRequestDto dto = new VerifyEmailRequestDto();
        dto.setToken("first");
        dto.setToken("second");
        assertEquals("second", dto.getToken());
        assertTrue(validator.validate(dto).isEmpty());
    }
}

