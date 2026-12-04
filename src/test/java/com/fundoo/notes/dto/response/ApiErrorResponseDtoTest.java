package com.fundoo.notes.dto.response;

/*
 * Class Name  : ApiErrorResponseDtoTest
 * Description : Tests ApiErrorResponseDto behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ApiErrorResponseDtoTest {

    // Verifies initializes all fields via parameterized constructor.
    @Test
    void initializesAllFieldsViaParameterizedConstructor() {
        LocalDateTime now = LocalDateTime.now();
        Map<String, String> errors = Map.of("email", "Email is required");

        ApiErrorResponseDto dto = new ApiErrorResponseDto(
                now, 400, "Bad Request", "Validation failed", "/api/users/register", errors);

        assertEquals(now, dto.getTimestamp());
        assertEquals(400, dto.getStatus());
        assertEquals("Bad Request", dto.getError());
        assertEquals("Validation failed", dto.getMessage());
        assertEquals("/api/users/register", dto.getPath());
        assertEquals(errors, dto.getValidationErrors());
    }

    // Verifies defaults to null and zero with no arg constructor.
    @Test
    void defaultsToNullAndZeroWithNoArgConstructor() {
        ApiErrorResponseDto empty = new ApiErrorResponseDto();
        assertNull(empty.getTimestamp());
        assertEquals(0, empty.getStatus());
        assertNull(empty.getError());
        assertNull(empty.getMessage());
        assertNull(empty.getPath());
        assertNull(empty.getValidationErrors());
    }

    // Verifies updates timestamp and status via setters.
    @Test
    void updatesTimestampAndStatusViaSetters() {
        ApiErrorResponseDto dto = new ApiErrorResponseDto();
        LocalDateTime updated = LocalDateTime.of(2026, 12, 4, 15, 0);
        dto.setTimestamp(updated);
        dto.setStatus(404);

        assertEquals(updated, dto.getTimestamp());
        assertEquals(404, dto.getStatus());
    }

    // Verifies updates error message and path via setters.
    @Test
    void updatesErrorMessageAndPathViaSetters() {
        ApiErrorResponseDto dto = new ApiErrorResponseDto();
        dto.setError("Not Found");
        dto.setMessage("Note not found");
        dto.setPath("/api/notes/99");

        assertEquals("Not Found", dto.getError());
        assertEquals("Note not found", dto.getMessage());
        assertEquals("/api/notes/99", dto.getPath());
    }

    // Verifies updates validation errors map via setter.
    @Test
    void updatesValidationErrorsMapViaSetter() {
        ApiErrorResponseDto dto = new ApiErrorResponseDto();
        Map<String, String> validationErrors = Map.of("title", "Title is required");
        dto.setValidationErrors(validationErrors);

        assertEquals(validationErrors, dto.getValidationErrors());
    }
}

