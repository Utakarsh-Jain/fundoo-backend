package com.fundoo.notes.exception;

/*
 * Class Name  : AttachmentNotFoundExceptionTest
 * Description : Tests AttachmentNotFoundException behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AttachmentNotFoundExceptionTest {

    // Verifies stores message.
    @Test
    void storesMessage() {
        AttachmentNotFoundException exception = new AttachmentNotFoundException("Attachment missing");
        assertEquals("Attachment missing", exception.getMessage());
    }

    // Verifies extends runtime exception.
    @Test
    void extendsRuntimeException() {
        assertInstanceOf(RuntimeException.class, new AttachmentNotFoundException("Attachment missing"));
    }

    // Verifies supports null message.
    @Test
    void supportsNullMessage() {
        AttachmentNotFoundException exception = new AttachmentNotFoundException(null);
        assertNull(exception.getMessage());
    }

    // Verifies supports empty message.
    @Test
    void supportsEmptyMessage() {
        AttachmentNotFoundException exception = new AttachmentNotFoundException("");
        assertEquals("", exception.getMessage());
    }

    // Verifies can be thrown and caught.
    @Test
    void canBeThrownAndCaught() {
        AttachmentNotFoundException thrown = assertThrows(AttachmentNotFoundException.class, () -> {
            throw new AttachmentNotFoundException("Missing file");
        });
        assertEquals("Missing file", thrown.getMessage());
    }
}

