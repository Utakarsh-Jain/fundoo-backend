package com.fundoo.notes.exception;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : DuplicateEmailExceptionTest
 * Description : Verifies DuplicateEmailException message and runtime type behavior.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class DuplicateEmailExceptionTest {
    // Ensures the exception stores the provided message.
    @Test void shouldStoreMessage() { assertEquals("exists", new DuplicateEmailException("exists").getMessage()); }
    /* Verifies the exception extends RuntimeException. */
    @Test void shouldBeRuntimeException() { assertInstanceOf(RuntimeException.class, new DuplicateEmailException("x")); }
    // Confirms the exact runtime class.
    @Test void shouldHaveCorrectType() { assertEquals(DuplicateEmailException.class, new DuplicateEmailException("x").getClass()); }
    /* Allows a null message without failing construction. */
    @Test void shouldAllowNullMessage() { assertNull(new DuplicateEmailException(null).getMessage()); }
    // Confirms the exception can be thrown and caught.
    @Test void shouldBeThrowable() { assertThrows(DuplicateEmailException.class, () -> { throw new DuplicateEmailException("boom"); }); } // inline: throw/catch
}