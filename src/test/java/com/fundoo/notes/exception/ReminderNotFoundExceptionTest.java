package com.fundoo.notes.exception;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : ReminderNotFoundExceptionTest
 * Description : Verifies ReminderNotFoundException message and runtime type behavior.
 * Author      : Utakarsh Jain
 * Date        : 26/11/2026
 */
class ReminderNotFoundExceptionTest {
    // Ensures the exception stores the provided message.
    @Test void shouldStoreMessage() { assertEquals("reminder missing", new ReminderNotFoundException("reminder missing").getMessage()); }
    /* Verifies the exception extends RuntimeException. */
    @Test void shouldBeRuntimeException() { assertInstanceOf(RuntimeException.class, new ReminderNotFoundException("x")); }
    // Confirms the exact runtime class.
    @Test void shouldHaveCorrectType() { assertEquals(ReminderNotFoundException.class, new ReminderNotFoundException("x").getClass()); }
    /* Allows a null message without failing construction. */
    @Test void shouldAllowNullMessage() { assertNull(new ReminderNotFoundException(null).getMessage()); }
    // Confirms the exception can be thrown and caught.
    @Test void shouldBeThrowable() { assertThrows(ReminderNotFoundException.class, () -> { throw new ReminderNotFoundException("boom"); }); } // inline: throw/catch
}