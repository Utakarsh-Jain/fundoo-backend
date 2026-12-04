package com.fundoo.notes.dto.response;

/*
 * Class Name  : UserProfileResponseDtoTest
 * Description : Tests UserProfileResponseDto behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class UserProfileResponseDtoTest {

    // Verifies initializes fields via parameterized constructor.
    @Test
    void initializesFieldsViaParameterizedConstructor() {
        UserProfileResponseDto dto = new UserProfileResponseDto("Utkarsh", "utkarsh@example.com");
        assertEquals("Utkarsh", dto.getFirstName());
        assertEquals("utkarsh@example.com", dto.getEmail());
    }

    // Verifies defaults to null with no arg constructor.
    @Test
    void defaultsToNullWithNoArgConstructor() {
        UserProfileResponseDto empty = new UserProfileResponseDto();
        assertNull(empty.getFirstName());
        assertNull(empty.getEmail());
    }

    // Verifies updates first name via setter.
    @Test
    void updatesFirstNameViaSetter() {
        UserProfileResponseDto dto = new UserProfileResponseDto();
        dto.setFirstName("Alex");
        assertEquals("Alex", dto.getFirstName());
    }

    // Verifies updates email via setter.
    @Test
    void updatesEmailViaSetter() {
        UserProfileResponseDto dto = new UserProfileResponseDto();
        dto.setEmail("alex@example.com");
        assertEquals("alex@example.com", dto.getEmail());
    }

    // Verifies overwrites existing profile fields.
    @Test
    void overwritesExistingProfileFields() {
        UserProfileResponseDto dto = new UserProfileResponseDto("Old", "old@example.com");
        dto.setFirstName("New");
        dto.setEmail("new@example.com");
        assertEquals("New", dto.getFirstName());
        assertEquals("new@example.com", dto.getEmail());
    }
}

