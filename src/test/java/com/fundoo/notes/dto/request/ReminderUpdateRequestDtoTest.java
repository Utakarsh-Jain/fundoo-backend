package com.fundoo.notes.dto.request;

/*
 * Class Name  : ReminderUpdateRequestDtoTest
 * Description : Tests ReminderUpdateRequestDto behavior and contracts.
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

class ReminderUpdateRequestDtoTest {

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

    // Verifies accepts future reminder time.
    @Test
    void acceptsFutureReminderTime() {
        ReminderUpdateRequestDto dto = new ReminderUpdateRequestDto();
        LocalDateTime future = LocalDateTime.now().plusHours(2);
        dto.setReminderTime(future);

        assertEquals(future, dto.getReminderTime());
        assertTrue(validator.validate(dto).isEmpty());
    }

    // Verifies rejects null or past reminder time.
    @Test
    void rejectsNullOrPastReminderTime() {
        ReminderUpdateRequestDto nullDto = new ReminderUpdateRequestDto();
        assertFalse(validator.validate(nullDto).isEmpty());

        ReminderUpdateRequestDto pastDto = new ReminderUpdateRequestDto();
        pastDto.setReminderTime(LocalDateTime.now().minusHours(1));
        assertFalse(validator.validate(pastDto).isEmpty());
    }

    // Verifies rejects null reminder time explicitly.
    @Test
    void rejectsNullReminderTimeExplicitly() {
        ReminderUpdateRequestDto dto = new ReminderUpdateRequestDto();
        dto.setReminderTime(null);
        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies rejects past reminder time explicitly.
    @Test
    void rejectsPastReminderTimeExplicitly() {
        ReminderUpdateRequestDto dto = new ReminderUpdateRequestDto();
        dto.setReminderTime(LocalDateTime.now().minusMinutes(1));
        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies updates reminder time via setter.
    @Test
    void updatesReminderTimeViaSetter() {
        ReminderUpdateRequestDto dto = new ReminderUpdateRequestDto();
        LocalDateTime first = LocalDateTime.now().plusHours(1);
        LocalDateTime second = LocalDateTime.now().plusHours(5);
        dto.setReminderTime(first);
        dto.setReminderTime(second);
        assertEquals(second, dto.getReminderTime());
        assertTrue(validator.validate(dto).isEmpty());
    }
}

