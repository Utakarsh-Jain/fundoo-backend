package com.fundoo.notes.exception;

/*
 * Class Name  : InvalidTokenExceptionTest
 * Description : Tests InvalidTokenException behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class InvalidTokenExceptionTest {

    // Verifies stores message.
    @Test
    void storesMessage() {
        InvalidTokenException exception = new InvalidTokenException("Invalid token");
        assertEquals("Invalid token", exception.getMessage());
    }

    // Verifies extends runtime exception.
    @Test
    void extendsRuntimeException() {
        assertInstanceOf(RuntimeException.class, new InvalidTokenException("Invalid token"));
    }

    // Verifies supports null message.
    @Test
    void supportsNullMessage() {
        assertNull(new InvalidTokenException(null).getMessage());
    }

    // Verifies supports empty message.
    @Test
    void supportsEmptyMessage() {
        assertEquals("", new InvalidTokenException("").getMessage());
    }

    // Verifies can be thrown and caught.
    @Test
    void canBeThrownAndCaught() {
        InvalidTokenException thrown = assertThrows(InvalidTokenException.class, () -> {
            throw new InvalidTokenException("Expired token");
        });
        assertEquals("Expired token", thrown.getMessage());
    }
}

