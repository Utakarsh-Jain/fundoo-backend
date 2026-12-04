package com.fundoo.notes.exception;

/*
 * Class Name  : DuplicateLabelExceptionTest
 * Description : Tests DuplicateLabelException behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DuplicateLabelExceptionTest {

    // Verifies stores message.
    @Test
    void storesMessage() {
        DuplicateLabelException exception = new DuplicateLabelException("Label already exists");
        assertEquals("Label already exists", exception.getMessage());
    }

    // Verifies extends runtime exception.
    @Test
    void extendsRuntimeException() {
        assertInstanceOf(RuntimeException.class, new DuplicateLabelException("Label already exists"));
    }

    // Verifies supports null message.
    @Test
    void supportsNullMessage() {
        assertNull(new DuplicateLabelException(null).getMessage());
    }

    // Verifies supports empty message.
    @Test
    void supportsEmptyMessage() {
        assertEquals("", new DuplicateLabelException("").getMessage());
    }

    // Verifies can be thrown and caught.
    @Test
    void canBeThrownAndCaught() {
        DuplicateLabelException thrown = assertThrows(DuplicateLabelException.class, () -> {
            throw new DuplicateLabelException("Duplicate label");
        });
        assertEquals("Duplicate label", thrown.getMessage());
    }
}

