package com.fundoo.notes.exception;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : LabelNotFoundExceptionTest
 * Description : Verifies LabelNotFoundException message and runtime type behavior.
 * Author      : Utakarsh Jain
 * Date        : 25/11/2026
 */
class LabelNotFoundExceptionTest {
    // Ensures the exception stores the provided message.
    @Test void shouldStoreMessage() { assertEquals("label missing", new LabelNotFoundException("label missing").getMessage()); }
    /* Verifies the exception extends RuntimeException. */
    @Test void shouldBeRuntimeException() { assertInstanceOf(RuntimeException.class, new LabelNotFoundException("x")); }
    // Confirms the exact runtime class.
    @Test void shouldHaveCorrectType() { assertEquals(LabelNotFoundException.class, new LabelNotFoundException("x").getClass()); }
    /* Allows a null message without failing construction. */
    @Test void shouldAllowNullMessage() { assertNull(new LabelNotFoundException(null).getMessage()); }
    // Confirms the exception can be thrown and caught.
    @Test void shouldBeThrowable() { assertThrows(LabelNotFoundException.class, () -> { throw new LabelNotFoundException("boom"); }); } // inline: throw/catch
}