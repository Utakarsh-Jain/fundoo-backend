package com.fundoo.notes.dto.response;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : LoginResponseDtoTest
 * Description : Verifies LoginResponseDto constructors and accessors.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class LoginResponseDtoTest {
    // Ensures constructor stores values.
    @Test void shouldCreateDtoWithConstructor() {
        LoginResponseDto dto = new LoginResponseDto("token", "ok");
        assertEquals("token", dto.getToken());
        assertEquals("ok", dto.getMessage());
    }

    /* Ensures setters update values. */
    @Test void shouldUpdateFieldsUsingSetters() {
        LoginResponseDto dto = new LoginResponseDto();
        dto.setToken("t2"); dto.setMessage("m2");
        assertEquals("t2", dto.getToken());
        assertEquals("m2", dto.getMessage());
    }

    // Default constructor creates empty dto.
    @Test void shouldCreateEmptyDto() {
        LoginResponseDto dto = new LoginResponseDto();
        assertNull(dto.getToken());
        assertNull(dto.getMessage());
    }

    /* Handles null token value. */
    @Test void shouldAllowNullToken() {
        LoginResponseDto dto = new LoginResponseDto(null, "ok");
        assertNull(dto.getToken()); // inline: null token
    }

    // Handles null message value.
    @Test void shouldAllowNullMessage() {
        LoginResponseDto dto = new LoginResponseDto("t", null);
        assertNull(dto.getMessage());
    }
}