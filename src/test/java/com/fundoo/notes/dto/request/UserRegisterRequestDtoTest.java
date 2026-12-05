package com.fundoo.notes.dto.request;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : UserRegisterRequestDtoTest
 * Description : Verifies UserRegisterRequestDto validation and accessors.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class UserRegisterRequestDtoTest {
    private static Validator validator;
    @BeforeAll static void setup() { validator = Validation.buildDefaultValidatorFactory().getValidator(); }

    // Accepts valid registration payload.
    @Test void shouldAcceptValidRegistrationRequest() {
        UserRegisterRequestDto dto = new UserRegisterRequestDto();
        dto.setFirstName("U"); dto.setEmail("u@e.com"); dto.setPassword("Password123");
        assertTrue(validator.validate(dto).isEmpty());
    }

    /* Rejects blank first name. */
    @Test void shouldRejectBlankFirstName() {
        UserRegisterRequestDto dto = new UserRegisterRequestDto();
        dto.setFirstName(" "); dto.setEmail("u@e.com"); dto.setPassword("Password123");
        assertFalse(validator.validate(dto).isEmpty());
    }

    // Rejects invalid email.
    @Test void shouldRejectInvalidEmail() {
        UserRegisterRequestDto dto = new UserRegisterRequestDto();
        dto.setFirstName("U"); dto.setEmail("bad"); dto.setPassword("Password123"); // inline: bad email
        assertFalse(validator.validate(dto).isEmpty());
    }

    /* Rejects blank password. */
    @Test void shouldRejectBlankPassword() {
        UserRegisterRequestDto dto = new UserRegisterRequestDto();
        dto.setFirstName("U"); dto.setEmail("u@e.com"); dto.setPassword("");
        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies getters return values.
    @Test void shouldReturnConfiguredValues() {
        UserRegisterRequestDto dto = new UserRegisterRequestDto();
        dto.setFirstName("U"); dto.setEmail("u@e.com"); dto.setPassword("Password123");
        assertEquals("U", dto.getFirstName());
        assertEquals("u@e.com", dto.getEmail());
    }
}