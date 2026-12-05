package com.fundoo.notes.dto.request;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : ReminderRequestDtoTest
 * Description : Validates ReminderRequestDto constraints and accessors.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class ReminderRequestDtoTest {
    private static Validator validator;
    @BeforeAll static void setup() { validator = Validation.buildDefaultValidatorFactory().getValidator(); }

    // Accepts a valid future reminder request.
    @Test void shouldAcceptValidReminderRequest() {
        ReminderRequestDto dto = new ReminderRequestDto();
        dto.setNoteId(1L);
        dto.setReminderTime(LocalDateTime.now().plusHours(1));
        assertTrue(validator.validate(dto).isEmpty());
    }

    /* Rejects missing note id. */
    @Test void shouldRejectMissingNoteId() {
        ReminderRequestDto dto = new ReminderRequestDto();
        dto.setReminderTime(LocalDateTime.now().plusHours(1));
        assertFalse(validator.validate(dto).isEmpty());
    }

    // Rejects missing reminder time.
    @Test void shouldRejectMissingReminderTime() {
        ReminderRequestDto dto = new ReminderRequestDto();
        dto.setNoteId(1L); // inline: only id provided
        assertFalse(validator.validate(dto).isEmpty());
    }

    /* Rejects past reminder time. */
    @Test void shouldRejectPastReminderTime() {
        ReminderRequestDto dto = new ReminderRequestDto();
        dto.setNoteId(1L);
        dto.setReminderTime(LocalDateTime.now().minusMinutes(1));
        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies getters return set values.
    @Test void shouldReturnConfiguredValues() {
        ReminderRequestDto dto = new ReminderRequestDto();
        LocalDateTime time = LocalDateTime.now().plusDays(1);
        dto.setNoteId(9L);
        dto.setReminderTime(time);
        assertEquals(9L, dto.getNoteId());
        assertEquals(time, dto.getReminderTime());
    }
}