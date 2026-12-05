package com.fundoo.notes.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : NoteNotFoundExceptionTest
 * Description : Verifies NoteNotFoundException behavior and message handling.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class NoteNotFoundExceptionTest {
    // Ensures message is stored.
    @Test void shouldStoreMessage() {
        assertEquals("missing", new NoteNotFoundException("missing").getMessage());
    }

    /* Verifies runtime exception type. */
    @Test void shouldBeRuntimeException() {
        assertTrue(new NoteNotFoundException("x") instanceof RuntimeException);
    }

    // Ensures instance type.
    @Test void shouldHaveCorrectType() {
        assertInstanceOf(NoteNotFoundException.class, new NoteNotFoundException("x"));
    }

    /* Handles null message. */
    @Test void shouldAllowNullMessage() {
        assertNull(new NoteNotFoundException(null).getMessage());
    }

    // Verifies throwable behavior.
    @Test void shouldBeThrowable() {
        assertThrows(NoteNotFoundException.class, () -> { throw new NoteNotFoundException("boom"); });
    }
}