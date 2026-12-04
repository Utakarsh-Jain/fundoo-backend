package com.fundoo.notes.exception;

/*
 * Class Name  : NoteNotFoundExceptionTest
 * Description : Tests NoteNotFoundException behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NoteNotFoundExceptionTest {

    // Verifies stores message.
    @Test
    void storesMessage() {
        NoteNotFoundException exception = new NoteNotFoundException("Note not found");
        assertEquals("Note not found", exception.getMessage());
    }

    // Verifies extends runtime exception.
    @Test
    void extendsRuntimeException() {
        assertInstanceOf(RuntimeException.class, new NoteNotFoundException("Note not found"));
    }

    // Verifies supports null message.
    @Test
    void supportsNullMessage() {
        assertNull(new NoteNotFoundException(null).getMessage());
    }

    // Verifies supports empty message.
    @Test
    void supportsEmptyMessage() {
        assertEquals("", new NoteNotFoundException("").getMessage());
    }

    // Verifies can be thrown and caught.
    @Test
    void canBeThrownAndCaught() {
        NoteNotFoundException thrown = assertThrows(NoteNotFoundException.class, () -> {
            throw new NoteNotFoundException("Missing note");
        });
        assertEquals("Missing note", thrown.getMessage());
    }
}

