package com.fundoo.notes.dto.response;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : NoteResponseDtoTest
 * Description : Verifies NoteResponseDto constructors and accessors.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class NoteResponseDtoTest {
    // Ensures all-args constructor stores values.
    @Test void shouldCreateDtoWithConstructor() {
        NoteResponseDto dto = new NoteResponseDto(1L, "T", "D", true, false, false);
        assertEquals(1L, dto.getId());
        assertEquals("T", dto.getTitle());
    }

    /* Verifies description and boolean flags. */
    @Test void shouldStoreDescriptionAndFlags() {
        NoteResponseDto dto = new NoteResponseDto(1L, "T", "D", true, false, true);
        assertEquals("D", dto.getDescription());
        assertTrue(dto.isPinned());
        assertTrue(dto.isTrashed());
    }

    // Ensures setters update values.
    @Test void shouldUpdateFieldsUsingSetters() {
        NoteResponseDto dto = new NoteResponseDto();
        dto.setId(5L); dto.setTitle("X"); dto.setDescription("Y"); // inline: set fields
        assertEquals(5L, dto.getId());
        assertEquals("X", dto.getTitle());
    }

    /* Verifies boolean setters. */
    @Test void shouldUpdateBooleanFlags() {
        NoteResponseDto dto = new NoteResponseDto();
        dto.setPinned(true); dto.setArchived(true); dto.setTrashed(false);
        assertTrue(dto.isPinned());
        assertTrue(dto.isArchived());
        assertFalse(dto.isTrashed());
    }

    // Ensures default constructor creates empty dto.
    @Test void shouldCreateEmptyDto() {
        NoteResponseDto dto = new NoteResponseDto();
        assertNull(dto.getId());
        assertNull(dto.getTitle());
        assertFalse(dto.isPinned());
    }
}