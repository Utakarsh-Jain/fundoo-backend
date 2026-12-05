package com.fundoo.notes.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : DuplicateEmailExceptionTest
 * Description : Verifies DuplicateEmailException behavior and message handling.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class DuplicateEmailExceptionTest {
    // Ensures message is stored.
    @Test void shouldStoreMessage() {
        var ex = new DuplicateEmailException("exists");
        assertEquals("exists", ex.getMessage());
    }

    /* Verifies it is a RuntimeException. */
    @Test void shouldBeRuntimeException() {
        assertTrue(new DuplicateEmailException("x") instanceof RuntimeException);
    }

    // Ensures type is correct.
    @Test void shouldHaveCorrectType() {
        Exception ex = new DuplicateEmailException("x");
        assertInstanceOf(DuplicateEmailException.class, ex);
    }

    /* Handles null message safely. */
    @Test void shouldAllowNullMessage() {
        var ex = new DuplicateEmailException(null);
        assertNull(ex.getMessage());
    }

    // Verifies throwable behavior.
    @Test void shouldBeThrowable() {
        assertThrows(DuplicateEmailException.class, () -> { throw new DuplicateEmailException("boom"); }); // inline: throw
    }
}