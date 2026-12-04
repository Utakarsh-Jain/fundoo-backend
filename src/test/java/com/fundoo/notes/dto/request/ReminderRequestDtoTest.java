package com.fundoo.notes.dto.request;

/*
 * Class Name  : ReminderRequestDtoTest
 * Description : Tests ReminderRequestDto behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ReminderRequestDtoTest {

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

    // Verifies accepts valid reminder request.
    @Test
    void acceptsValidReminderRequest() {
        ReminderRequestDto dto = new ReminderRequestDto();
        LocalDateTime future = LocalDateTime.now().plusDays(1);
        dto.setNoteId(5L);
        dto.setReminderTime(future);

        assertEquals(5L, dto.getNoteId());
        assertEquals(future, dto.getReminderTime());
        assertTrue(validator.validate(dto).isEmpty());
    }

    // Verifies rejects null note id or past time.
    @Test
    void rejectsNullNoteIdOrPastTime() {
        ReminderRequestDto dto = new ReminderRequestDto();
        dto.setNoteId(null);
        dto.setReminderTime(LocalDateTime.now().minusMinutes(5));

        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies rejects null note id with future time.
    @Test
    void rejectsNullNoteIdWithFutureTime() {
        ReminderRequestDto dto = new ReminderRequestDto();
        dto.setNoteId(null);
        dto.setReminderTime(LocalDateTime.now().plusHours(1));
        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies rejects null reminder time.
    @Test
    void rejectsNullReminderTime() {
        ReminderRequestDto dto = new ReminderRequestDto();
        dto.setNoteId(1L);
        dto.setReminderTime(null);
        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies rejects past reminder time with valid note id.
    @Test
    void rejectsPastReminderTimeWithValidNoteId() {
        ReminderRequestDto dto = new ReminderRequestDto();
        dto.setNoteId(1L);
        dto.setReminderTime(LocalDateTime.now().minusSeconds(10));
        assertFalse(validator.validate(dto).isEmpty());
    }
}

