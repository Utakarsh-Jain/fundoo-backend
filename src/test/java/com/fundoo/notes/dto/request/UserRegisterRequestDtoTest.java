package com.fundoo.notes.dto.request;

/*
 * Class Name  : UserRegisterRequestDtoTest
 * Description : Tests UserRegisterRequestDto behavior and contracts.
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

class UserRegisterRequestDtoTest {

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

    // Verifies accepts valid user registration request.
    @Test
    void acceptsValidUserRegistrationRequest() {
        UserRegisterRequestDto dto = new UserRegisterRequestDto();
        dto.setFirstName("Utkarsh");
        dto.setEmail("utkarsh@example.com");
        dto.setPassword("Password123");

        assertEquals("Utkarsh", dto.getFirstName());
        assertEquals("utkarsh@example.com", dto.getEmail());
        assertEquals("Password123", dto.getPassword());
        assertTrue(validator.validate(dto).isEmpty());
    }

    // Verifies rejects missing required fields.
    @Test
    void rejectsMissingRequiredFields() {
        UserRegisterRequestDto dto = new UserRegisterRequestDto();
        dto.setFirstName("");
        dto.setEmail("invalid");
        dto.setPassword("");

        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies rejects blank first name.
    @Test
    void rejectsBlankFirstName() {
        UserRegisterRequestDto dto = new UserRegisterRequestDto();
        dto.setFirstName("   ");
        dto.setEmail("utkarsh@example.com");
        dto.setPassword("Password123");
        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies rejects invalid email format.
    @Test
    void rejectsInvalidEmailFormat() {
        UserRegisterRequestDto dto = new UserRegisterRequestDto();
        dto.setFirstName("Utkarsh");
        dto.setEmail("not-valid");
        dto.setPassword("Password123");
        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies rejects null password.
    @Test
    void rejectsNullPassword() {
        UserRegisterRequestDto dto = new UserRegisterRequestDto();
        dto.setFirstName("Utkarsh");
        dto.setEmail("utkarsh@example.com");
        dto.setPassword(null);
        assertFalse(validator.validate(dto).isEmpty());
    }
}

