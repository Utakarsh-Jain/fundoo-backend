package com.fundoo.notes.dto.response;

/*
 * Class Name  : LabelResponseDtoTest
 * Description : Tests LabelResponseDto behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class LabelResponseDtoTest {

    // Verifies initializes fields via parameterized constructor.
    @Test
    void initializesFieldsViaParameterizedConstructor() {
        LabelResponseDto dto = new LabelResponseDto(1L, "Work");
        assertEquals(1L, dto.getId());
        assertEquals("Work", dto.getName());
    }

    // Verifies defaults to null with no arg constructor.
    @Test
    void defaultsToNullWithNoArgConstructor() {
        LabelResponseDto empty = new LabelResponseDto();
        assertNull(empty.getId());
        assertNull(empty.getName());
    }

    // Verifies updates id via setter.
    @Test
    void updatesIdViaSetter() {
        LabelResponseDto dto = new LabelResponseDto();
        dto.setId(2L);
        assertEquals(2L, dto.getId());
    }

    // Verifies updates name via setter.
    @Test
    void updatesNameViaSetter() {
        LabelResponseDto dto = new LabelResponseDto();
        dto.setName("Personal");
        assertEquals("Personal", dto.getName());
    }

    // Verifies overwrites existing fields via setters.
    @Test
    void overwritesExistingFieldsViaSetters() {
        LabelResponseDto dto = new LabelResponseDto(1L, "Old");
        dto.setId(9L);
        dto.setName("New");
        assertEquals(9L, dto.getId());
        assertEquals("New", dto.getName());
    }
}

