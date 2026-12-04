package com.fundoo.notes.exception;

/*
 * Class Name  : ReminderNotFoundExceptionTest
 * Description : Tests ReminderNotFoundException behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ReminderNotFoundExceptionTest {

    // Verifies stores message.
    @Test
    void storesMessage() {
        ReminderNotFoundException exception = new ReminderNotFoundException("Reminder not found");
        assertEquals("Reminder not found", exception.getMessage());
    }

    // Verifies extends runtime exception.
    @Test
    void extendsRuntimeException() {
        assertInstanceOf(RuntimeException.class, new ReminderNotFoundException("Reminder not found"));
    }

    // Verifies supports null message.
    @Test
    void supportsNullMessage() {
        assertNull(new ReminderNotFoundException(null).getMessage());
    }

    // Verifies supports empty message.
    @Test
    void supportsEmptyMessage() {
        assertEquals("", new ReminderNotFoundException("").getMessage());
    }

    // Verifies can be thrown and caught.
    @Test
    void canBeThrownAndCaught() {
        ReminderNotFoundException thrown = assertThrows(ReminderNotFoundException.class, () -> {
            throw new ReminderNotFoundException("Missing reminder");
        });
        assertEquals("Missing reminder", thrown.getMessage());
    }
}

