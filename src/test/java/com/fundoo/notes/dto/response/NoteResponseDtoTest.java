package com.fundoo.notes.dto.response;

/*
 * Class Name  : NoteResponseDtoTest
 * Description : Tests NoteResponseDto behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NoteResponseDtoTest {

    // Verifies initializes all fields via parameterized constructor.
    @Test
    void initializesAllFieldsViaParameterizedConstructor() {
        List<LabelResponseDto> labels = List.of(new LabelResponseDto(1L, "Work"));
        NoteResponseDto dto = new NoteResponseDto(10L, "Title", "Desc", true, false, false, labels);

        assertEquals(10L, dto.getId());
        assertEquals("Title", dto.getTitle());
        assertEquals("Desc", dto.getDescription());
        assertTrue(dto.isPinned());
        assertFalse(dto.isArchived());
        assertFalse(dto.isTrashed());
        assertEquals(labels, dto.getLabels());
    }

    // Verifies defaults to empty values with no arg constructor.
    @Test
    void defaultsToEmptyValuesWithNoArgConstructor() {
        NoteResponseDto empty = new NoteResponseDto();
        assertNull(empty.getId());
        assertNull(empty.getTitle());
        assertNull(empty.getDescription());
        assertFalse(empty.isPinned());
        assertFalse(empty.isArchived());
        assertFalse(empty.isTrashed());
        assertNull(empty.getLabels());
    }

    // Verifies updates id title and description via setters.
    @Test
    void updatesIdTitleAndDescriptionViaSetters() {
        NoteResponseDto dto = new NoteResponseDto();
        dto.setId(20L);
        dto.setTitle("Updated");
        dto.setDescription("Body");

        assertEquals(20L, dto.getId());
        assertEquals("Updated", dto.getTitle());
        assertEquals("Body", dto.getDescription());
    }

    // Verifies updates lifecycle flags via setters.
    @Test
    void updatesLifecycleFlagsViaSetters() {
        NoteResponseDto dto = new NoteResponseDto();
        dto.setPinned(true);
        dto.setArchived(true);
        dto.setTrashed(true);

        assertTrue(dto.isPinned());
        assertTrue(dto.isArchived());
        assertTrue(dto.isTrashed());
    }

    // Verifies updates labels list via setter.
    @Test
    void updatesLabelsListViaSetter() {
        NoteResponseDto dto = new NoteResponseDto();
        List<LabelResponseDto> labels = List.of(new LabelResponseDto(2L, "Ideas"));
        dto.setLabels(labels);

        assertEquals(1, dto.getLabels().size());
        assertEquals("Ideas", dto.getLabels().get(0).getName());
    }
}

