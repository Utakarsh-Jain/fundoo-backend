package com.fundoo.notes.exception;

/*
 * Class Name  : DuplicateReminderExceptionTest
 * Description : Tests DuplicateReminderException behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DuplicateReminderExceptionTest {

    // Verifies stores message.
    @Test
    void storesMessage() {
        DuplicateReminderException exception = new DuplicateReminderException("Reminder already exists");
        assertEquals("Reminder already exists", exception.getMessage());
    }

    // Verifies extends runtime exception.
    @Test
    void extendsRuntimeException() {
        assertInstanceOf(RuntimeException.class, new DuplicateReminderException("Reminder already exists"));
    }

    // Verifies supports null message.
    @Test
    void supportsNullMessage() {
        assertNull(new DuplicateReminderException(null).getMessage());
    }

    // Verifies supports empty message.
    @Test
    void supportsEmptyMessage() {
        assertEquals("", new DuplicateReminderException("").getMessage());
    }

    // Verifies can be thrown and caught.
    @Test
    void canBeThrownAndCaught() {
        DuplicateReminderException thrown = assertThrows(DuplicateReminderException.class, () -> {
            throw new DuplicateReminderException("Duplicate reminder");
        });
        assertEquals("Duplicate reminder", thrown.getMessage());
    }
}

