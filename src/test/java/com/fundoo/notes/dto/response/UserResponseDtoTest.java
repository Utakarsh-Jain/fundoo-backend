package com.fundoo.notes.dto.response;

/*
 * Class Name  : UserResponseDtoTest
 * Description : Tests UserResponseDto behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class UserResponseDtoTest {

    // Verifies initializes fields via parameterized constructor.
    @Test
    void initializesFieldsViaParameterizedConstructor() {
        UserResponseDto dto = new UserResponseDto(1L, "Utkarsh", "utkarsh@example.com");
        assertEquals(1L, dto.getId());
        assertEquals("Utkarsh", dto.getFirstName());
        assertEquals("utkarsh@example.com", dto.getEmail());
    }

    // Verifies defaults to null with no arg constructor.
    @Test
    void defaultsToNullWithNoArgConstructor() {
        UserResponseDto empty = new UserResponseDto();
        assertNull(empty.getId());
        assertNull(empty.getFirstName());
        assertNull(empty.getEmail());
    }

    // Verifies updates id via setter.
    @Test
    void updatesIdViaSetter() {
        UserResponseDto dto = new UserResponseDto();
        dto.setId(2L);
        assertEquals(2L, dto.getId());
    }

    // Verifies updates first name via setter.
    @Test
    void updatesFirstNameViaSetter() {
        UserResponseDto dto = new UserResponseDto();
        dto.setFirstName("Alex");
        assertEquals("Alex", dto.getFirstName());
    }

    // Verifies updates email via setter.
    @Test
    void updatesEmailViaSetter() {
        UserResponseDto dto = new UserResponseDto();
        dto.setEmail("alex@example.com");
        assertEquals("alex@example.com", dto.getEmail());
    }
}

