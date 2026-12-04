package com.fundoo.notes.exception;

/*
 * Class Name  : LabelNotFoundExceptionTest
 * Description : Tests LabelNotFoundException behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LabelNotFoundExceptionTest {

    // Verifies stores message.
    @Test
    void storesMessage() {
        LabelNotFoundException exception = new LabelNotFoundException("Label not found");
        assertEquals("Label not found", exception.getMessage());
    }

    // Verifies extends runtime exception.
    @Test
    void extendsRuntimeException() {
        assertInstanceOf(RuntimeException.class, new LabelNotFoundException("Label not found"));
    }

    // Verifies supports null message.
    @Test
    void supportsNullMessage() {
        assertNull(new LabelNotFoundException(null).getMessage());
    }

    // Verifies supports empty message.
    @Test
    void supportsEmptyMessage() {
        assertEquals("", new LabelNotFoundException("").getMessage());
    }

    // Verifies can be thrown and caught.
    @Test
    void canBeThrownAndCaught() {
        LabelNotFoundException thrown = assertThrows(LabelNotFoundException.class, () -> {
            throw new LabelNotFoundException("Missing label");
        });
        assertEquals("Missing label", thrown.getMessage());
    }
}

