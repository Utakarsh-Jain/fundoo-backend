package com.fundoo.notes.exception;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : NoteNotFoundExceptionTest
 * Description : Verifies NoteNotFoundException message and runtime type behavior.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class NoteNotFoundExceptionTest {
    // Ensures the exception stores the provided message.
    @Test void shouldStoreMessage() { assertEquals("missing note", new NoteNotFoundException("missing note").getMessage()); }
    /* Verifies the exception extends RuntimeException. */
    @Test void shouldBeRuntimeException() { assertInstanceOf(RuntimeException.class, new NoteNotFoundException("x")); }
    // Confirms the exact runtime class.
    @Test void shouldHaveCorrectType() { assertEquals(NoteNotFoundException.class, new NoteNotFoundException("x").getClass()); }
    /* Allows a null message without failing construction. */
    @Test void shouldAllowNullMessage() { assertNull(new NoteNotFoundException(null).getMessage()); }
    // Confirms the exception can be thrown and caught.
    @Test void shouldBeThrowable() { assertThrows(NoteNotFoundException.class, () -> { throw new NoteNotFoundException("boom"); }); } // inline: throw/catch
}