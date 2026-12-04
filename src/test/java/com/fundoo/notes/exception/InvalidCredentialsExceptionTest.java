package com.fundoo.notes.exception;

/*
 * Class Name  : InvalidCredentialsExceptionTest
 * Description : Tests InvalidCredentialsException behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class InvalidCredentialsExceptionTest {

    // Verifies stores message.
    @Test
    void storesMessage() {
        InvalidCredentialsException exception = new InvalidCredentialsException("Invalid credentials");
        assertEquals("Invalid credentials", exception.getMessage());
    }

    // Verifies extends runtime exception.
    @Test
    void extendsRuntimeException() {
        assertInstanceOf(RuntimeException.class, new InvalidCredentialsException("Invalid credentials"));
    }

    // Verifies supports null message.
    @Test
    void supportsNullMessage() {
        assertNull(new InvalidCredentialsException(null).getMessage());
    }

    // Verifies supports empty message.
    @Test
    void supportsEmptyMessage() {
        assertEquals("", new InvalidCredentialsException("").getMessage());
    }

    // Verifies can be thrown and caught.
    @Test
    void canBeThrownAndCaught() {
        InvalidCredentialsException thrown = assertThrows(InvalidCredentialsException.class, () -> {
            throw new InvalidCredentialsException("Wrong password");
        });
        assertEquals("Wrong password", thrown.getMessage());
    }
}

