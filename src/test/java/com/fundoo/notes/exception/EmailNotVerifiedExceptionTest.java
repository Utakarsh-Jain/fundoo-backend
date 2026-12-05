package com.fundoo.notes.exception;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : EmailNotVerifiedExceptionTest
 * Description : Verifies EmailNotVerifiedException message and runtime type behavior.
 * Author      : Utakarsh Jain
 * Date        : 26/11/2026
 */
class EmailNotVerifiedExceptionTest {
    // Ensures the exception stores the provided message.
    @Test void shouldStoreMessage() { assertEquals("verify email", new EmailNotVerifiedException("verify email").getMessage()); }
    /* Verifies the exception extends RuntimeException. */
    @Test void shouldBeRuntimeException() { assertInstanceOf(RuntimeException.class, new EmailNotVerifiedException("x")); }
    // Confirms the exact runtime class.
    @Test void shouldHaveCorrectType() { assertEquals(EmailNotVerifiedException.class, new EmailNotVerifiedException("x").getClass()); }
    /* Allows a null message without failing construction. */
    @Test void shouldAllowNullMessage() { assertNull(new EmailNotVerifiedException(null).getMessage()); }
    // Confirms the exception can be thrown and caught.
    @Test void shouldBeThrowable() { assertThrows(EmailNotVerifiedException.class, () -> { throw new EmailNotVerifiedException("boom"); }); } // inline: throw/catch
}