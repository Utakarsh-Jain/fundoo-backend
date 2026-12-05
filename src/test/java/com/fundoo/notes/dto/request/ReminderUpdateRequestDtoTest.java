package com.fundoo.notes.dto.request;
import jakarta.validation.Validation; import jakarta.validation.Validator; import org.junit.jupiter.api.BeforeAll; import org.junit.jupiter.api.Test; import java.time.LocalDateTime; import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : ReminderUpdateRequestDtoTest
 * Description : Verifies ReminderUpdateRequestDto validation and accessors.
 * Author      : Utakarsh Jain
 * Date        : 26/11/2026
 */
class ReminderUpdateRequestDtoTest {
    private static Validator validator;
    @BeforeAll static void setup(){ validator = Validation.buildDefaultValidatorFactory().getValidator(); }
    // Accepts future time.
    @Test void shouldAcceptFutureTime(){ ReminderUpdateRequestDto dto=new ReminderUpdateRequestDto(); dto.setReminderTime(LocalDateTime.now().plusHours(1)); assertTrue(validator.validate(dto).isEmpty()); }
    /* Rejects null time. */
    @Test void shouldRejectNullTime(){ ReminderUpdateRequestDto dto=new ReminderUpdateRequestDto(); assertFalse(validator.validate(dto).isEmpty()); }
    // Rejects past time.
    @Test void shouldRejectPastTime(){ ReminderUpdateRequestDto dto=new ReminderUpdateRequestDto(); dto.setReminderTime(LocalDateTime.now().minusMinutes(1)); assertFalse(validator.validate(dto).isEmpty()); }
    /* Getter returns time. */
    @Test void shouldReturnReminderTime(){ LocalDateTime t=LocalDateTime.now().plusDays(1); ReminderUpdateRequestDto dto=new ReminderUpdateRequestDto(); dto.setReminderTime(t); assertEquals(t, dto.getReminderTime()); }
    // Setter updates time.
    @Test void shouldUpdateReminderTime(){ ReminderUpdateRequestDto dto=new ReminderUpdateRequestDto(); LocalDateTime t=LocalDateTime.now().plusDays(2); dto.setReminderTime(LocalDateTime.now().plusDays(1)); dto.setReminderTime(t); assertEquals(t, dto.getReminderTime()); } // inline
}