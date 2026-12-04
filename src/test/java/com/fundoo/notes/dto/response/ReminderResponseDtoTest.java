package com.fundoo.notes.dto.response;

/*
 * Class Name  : ReminderResponseDtoTest
 * Description : Tests ReminderResponseDto behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ReminderResponseDtoTest {

    // Verifies initializes all fields via parameterized constructor.
    @Test
    void initializesAllFieldsViaParameterizedConstructor() {
        LocalDateTime time = LocalDateTime.now().plusDays(1);
        ReminderResponseDto dto = new ReminderResponseDto(1L, 2L, "Note Title", time);

        assertEquals(1L, dto.getId());
        assertEquals(2L, dto.getNoteId());
        assertEquals("Note Title", dto.getNoteTitle());
        assertEquals(time, dto.getReminderTime());
    }

    // Verifies defaults to null fields with no arg constructor.
    @Test
    void defaultsToNullFieldsWithNoArgConstructor() {
        ReminderResponseDto empty = new ReminderResponseDto();
        assertNull(empty.getId());
        assertNull(empty.getNoteId());
        assertNull(empty.getNoteTitle());
        assertNull(empty.getReminderTime());
    }

    // Verifies updates id and note id via setters.
    @Test
    void updatesIdAndNoteIdViaSetters() {
        ReminderResponseDto dto = new ReminderResponseDto();
        dto.setId(3L);
        dto.setNoteId(4L);

        assertEquals(3L, dto.getId());
        assertEquals(4L, dto.getNoteId());
    }

    // Verifies updates note title via setter.
    @Test
    void updatesNoteTitleViaSetter() {
        ReminderResponseDto dto = new ReminderResponseDto();
        dto.setNoteTitle("Another Note");
        assertEquals("Another Note", dto.getNoteTitle());
    }

    // Verifies updates reminder time via setter.
    @Test
    void updatesReminderTimeViaSetter() {
        ReminderResponseDto dto = new ReminderResponseDto();
        LocalDateTime later = LocalDateTime.of(2026, 12, 20, 9, 0);
        dto.setReminderTime(later);
        assertEquals(later, dto.getReminderTime());
    }
}

