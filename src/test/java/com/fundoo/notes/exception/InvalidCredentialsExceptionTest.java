package com.fundoo.notes.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : InvalidCredentialsExceptionTest
 * Description : Verifies InvalidCredentialsException behavior and message handling.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class InvalidCredentialsExceptionTest {
    // Ensures message is stored.
    @Test void shouldStoreMessage() {
        assertEquals("bad", new InvalidCredentialsException("bad").getMessage());
    }

    /* Verifies runtime exception type. */
    @Test void shouldBeRuntimeException() {
        assertTrue(new InvalidCredentialsException("x") instanceof RuntimeException);
    }

    // Ensures instance type.
    @Test void shouldHaveCorrectType() {
        assertInstanceOf(InvalidCredentialsException.class, new InvalidCredentialsException("x"));
    }

    /* Handles null message. */
    @Test void shouldAllowNullMessage() {
        assertNull(new InvalidCredentialsException(null).getMessage());
    }

    // Verifies throwable behavior.
    @Test void shouldBeThrowable() {
        assertThrows(InvalidCredentialsException.class, () -> { throw new InvalidCredentialsException("boom"); });
    }
}