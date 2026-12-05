package com.fundoo.notes.dto.request;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : LoginRequestDtoTest
 * Description : Verifies LoginRequestDto validation and accessors.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class LoginRequestDtoTest {
    private static Validator validator;
    @BeforeAll static void setup() { validator = Validation.buildDefaultValidatorFactory().getValidator(); }

    // Accepts valid login payload.
    @Test void shouldAcceptValidLoginRequest() {
        LoginRequestDto dto = new LoginRequestDto();
        dto.setEmail("u@e.com"); dto.setPassword("Password123");
        assertTrue(validator.validate(dto).isEmpty());
    }

    /* Rejects invalid email format. */
    @Test void shouldRejectInvalidEmail() {
        LoginRequestDto dto = new LoginRequestDto();
        dto.setEmail("bad"); dto.setPassword("Password123");
        assertFalse(validator.validate(dto).isEmpty());
    }

    // Rejects blank password.
    @Test void shouldRejectBlankPassword() {
        LoginRequestDto dto = new LoginRequestDto();
        dto.setEmail("u@e.com"); dto.setPassword(" "); // inline: blank password
        assertFalse(validator.validate(dto).isEmpty());
    }

    /* Verifies getters return values. */
    @Test void shouldReturnConfiguredValues() {
        LoginRequestDto dto = new LoginRequestDto();
        dto.setEmail("u@e.com"); dto.setPassword("Password123");
        assertEquals("u@e.com", dto.getEmail());
        assertEquals("Password123", dto.getPassword());
    }

    // Rejects blank email.
    @Test void shouldRejectBlankEmail() {
        LoginRequestDto dto = new LoginRequestDto();
        dto.setEmail(""); dto.setPassword("Password123");
        assertFalse(validator.validate(dto).isEmpty());
    }
}