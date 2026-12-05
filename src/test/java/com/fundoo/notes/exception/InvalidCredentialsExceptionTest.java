package com.fundoo.notes.exception;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : InvalidCredentialsExceptionTest
 * Description : Verifies InvalidCredentialsException message and runtime type behavior.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class InvalidCredentialsExceptionTest {
    // Ensures the exception stores the provided message.
    @Test void shouldStoreMessage() { assertEquals("bad creds", new InvalidCredentialsException("bad creds").getMessage()); }
    /* Verifies the exception extends RuntimeException. */
    @Test void shouldBeRuntimeException() { assertInstanceOf(RuntimeException.class, new InvalidCredentialsException("x")); }
    // Confirms the exact runtime class.
    @Test void shouldHaveCorrectType() { assertEquals(InvalidCredentialsException.class, new InvalidCredentialsException("x").getClass()); }
    /* Allows a null message without failing construction. */
    @Test void shouldAllowNullMessage() { assertNull(new InvalidCredentialsException(null).getMessage()); }
    // Confirms the exception can be thrown and caught.
    @Test void shouldBeThrowable() { assertThrows(InvalidCredentialsException.class, () -> { throw new InvalidCredentialsException("boom"); }); } // inline: throw/catch
}