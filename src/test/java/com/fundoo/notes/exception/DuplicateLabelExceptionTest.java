package com.fundoo.notes.exception;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : DuplicateLabelExceptionTest
 * Description : Verifies DuplicateLabelException message and runtime type behavior.
 * Author      : Utakarsh Jain
 * Date        : 25/11/2026
 */
class DuplicateLabelExceptionTest {
    // Ensures the exception stores the provided message.
    @Test void shouldStoreMessage() { assertEquals("duplicate label", new DuplicateLabelException("duplicate label").getMessage()); }
    /* Verifies the exception extends RuntimeException. */
    @Test void shouldBeRuntimeException() { assertInstanceOf(RuntimeException.class, new DuplicateLabelException("x")); }
    // Confirms the exact runtime class.
    @Test void shouldHaveCorrectType() { assertEquals(DuplicateLabelException.class, new DuplicateLabelException("x").getClass()); }
    /* Allows a null message without failing construction. */
    @Test void shouldAllowNullMessage() { assertNull(new DuplicateLabelException(null).getMessage()); }
    // Confirms the exception can be thrown and caught.
    @Test void shouldBeThrowable() { assertThrows(DuplicateLabelException.class, () -> { throw new DuplicateLabelException("boom"); }); } // inline: throw/catch
}