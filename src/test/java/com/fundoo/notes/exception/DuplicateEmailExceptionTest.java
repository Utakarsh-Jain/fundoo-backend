package com.fundoo.notes.exception;

/*
 * Class Name  : DuplicateEmailExceptionTest
 * Description : Tests DuplicateEmailException behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DuplicateEmailExceptionTest {

    // Verifies stores message.
    @Test
    void storesMessage() {
        DuplicateEmailException exception = new DuplicateEmailException("Email already exists");
        assertEquals("Email already exists", exception.getMessage());
    }

    // Verifies extends runtime exception.
    @Test
    void extendsRuntimeException() {
        assertInstanceOf(RuntimeException.class, new DuplicateEmailException("Email already exists"));
    }

    // Verifies supports null message.
    @Test
    void supportsNullMessage() {
        assertNull(new DuplicateEmailException(null).getMessage());
    }

    // Verifies supports empty message.
    @Test
    void supportsEmptyMessage() {
        assertEquals("", new DuplicateEmailException("").getMessage());
    }

    // Verifies can be thrown and caught.
    @Test
    void canBeThrownAndCaught() {
        DuplicateEmailException thrown = assertThrows(DuplicateEmailException.class, () -> {
            throw new DuplicateEmailException("Duplicate");
        });
        assertEquals("Duplicate", thrown.getMessage());
    }
}

