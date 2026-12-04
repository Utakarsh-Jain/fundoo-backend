package com.fundoo.notes.dto.request;

/*
 * Class Name  : EmailRequestDtoTest
 * Description : Tests EmailRequestDto behavior and contracts.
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

class EmailRequestDtoTest {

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

    // Verifies accepts valid email.
    @Test
    void acceptsValidEmail() {
        EmailRequestDto dto = new EmailRequestDto();
        dto.setEmail("user@example.com");

        assertEquals("user@example.com", dto.getEmail());
        assertTrue(validator.validate(dto).isEmpty());
    }

    // Verifies rejects blank or invalid email.
    @Test
    void rejectsBlankOrInvalidEmail() {
        EmailRequestDto blank = new EmailRequestDto();
        blank.setEmail(" ");
        assertFalse(validator.validate(blank).isEmpty());

        EmailRequestDto invalid = new EmailRequestDto();
        invalid.setEmail("not-an-email");
        assertFalse(validator.validate(invalid).isEmpty());
    }

    // Verifies rejects null email.
    @Test
    void rejectsNullEmail() {
        EmailRequestDto dto = new EmailRequestDto();
        dto.setEmail(null);
        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies rejects empty email.
    @Test
    void rejectsEmptyEmail() {
        EmailRequestDto dto = new EmailRequestDto();
        dto.setEmail("");
        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies updates email via setter.
    @Test
    void updatesEmailViaSetter() {
        EmailRequestDto dto = new EmailRequestDto();
        dto.setEmail("first@example.com");
        dto.setEmail("second@example.com");
        assertEquals("second@example.com", dto.getEmail());
        assertTrue(validator.validate(dto).isEmpty());
    }
}

