package com.fundoo.notes.exception;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : InvalidTokenExceptionTest
 * Description : Verifies InvalidTokenException message and runtime type behavior.
 * Author      : Utakarsh Jain
 * Date        : 26/11/2026
 */
class InvalidTokenExceptionTest {
    // Ensures the exception stores the provided message.
    @Test void shouldStoreMessage() { assertEquals("invalid token", new InvalidTokenException("invalid token").getMessage()); }
    /* Verifies the exception extends RuntimeException. */
    @Test void shouldBeRuntimeException() { assertInstanceOf(RuntimeException.class, new InvalidTokenException("x")); }
    // Confirms the exact runtime class.
    @Test void shouldHaveCorrectType() { assertEquals(InvalidTokenException.class, new InvalidTokenException("x").getClass()); }
    /* Allows a null message without failing construction. */
    @Test void shouldAllowNullMessage() { assertNull(new InvalidTokenException(null).getMessage()); }
    // Confirms the exception can be thrown and caught.
    @Test void shouldBeThrowable() { assertThrows(InvalidTokenException.class, () -> { throw new InvalidTokenException("boom"); }); } // inline: throw/catch
}