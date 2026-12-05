package com.fundoo.notes.exception;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : DuplicateReminderExceptionTest
 * Description : Verifies DuplicateReminderException message and runtime type behavior.
 * Author      : Utakarsh Jain
 * Date        : 26/11/2026
 */
class DuplicateReminderExceptionTest {
    // Ensures the exception stores the provided message.
    @Test void shouldStoreMessage() { assertEquals("duplicate reminder", new DuplicateReminderException("duplicate reminder").getMessage()); }
    /* Verifies the exception extends RuntimeException. */
    @Test void shouldBeRuntimeException() { assertInstanceOf(RuntimeException.class, new DuplicateReminderException("x")); }
    // Confirms the exact runtime class.
    @Test void shouldHaveCorrectType() { assertEquals(DuplicateReminderException.class, new DuplicateReminderException("x").getClass()); }
    /* Allows a null message without failing construction. */
    @Test void shouldAllowNullMessage() { assertNull(new DuplicateReminderException(null).getMessage()); }
    // Confirms the exception can be thrown and caught.
    @Test void shouldBeThrowable() { assertThrows(DuplicateReminderException.class, () -> { throw new DuplicateReminderException("boom"); }); } // inline: throw/catch
}