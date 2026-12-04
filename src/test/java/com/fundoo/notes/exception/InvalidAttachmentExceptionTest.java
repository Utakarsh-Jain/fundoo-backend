package com.fundoo.notes.exception;

/*
 * Class Name  : InvalidAttachmentExceptionTest
 * Description : Tests InvalidAttachmentException behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class InvalidAttachmentExceptionTest {

    // Verifies stores message.
    @Test
    void storesMessage() {
        InvalidAttachmentException exception = new InvalidAttachmentException("Invalid file type");
        assertEquals("Invalid file type", exception.getMessage());
    }

    // Verifies extends runtime exception.
    @Test
    void extendsRuntimeException() {
        assertInstanceOf(RuntimeException.class, new InvalidAttachmentException("Invalid file type"));
    }

    // Verifies supports null message.
    @Test
    void supportsNullMessage() {
        assertNull(new InvalidAttachmentException(null).getMessage());
    }

    // Verifies supports empty message.
    @Test
    void supportsEmptyMessage() {
        assertEquals("", new InvalidAttachmentException("").getMessage());
    }

    // Verifies can be thrown and caught.
    @Test
    void canBeThrownAndCaught() {
        InvalidAttachmentException thrown = assertThrows(InvalidAttachmentException.class, () -> {
            throw new InvalidAttachmentException("Bad attachment");
        });
        assertEquals("Bad attachment", thrown.getMessage());
    }
}

