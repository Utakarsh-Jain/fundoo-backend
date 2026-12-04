package com.fundoo.notes.exception;

/*
 * Class Name  : EmailNotVerifiedExceptionTest
 * Description : Tests EmailNotVerifiedException behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EmailNotVerifiedExceptionTest {

    // Verifies stores message.
    @Test
    void storesMessage() {
        EmailNotVerifiedException exception = new EmailNotVerifiedException("Email not verified");
        assertEquals("Email not verified", exception.getMessage());
    }

    // Verifies extends runtime exception.
    @Test
    void extendsRuntimeException() {
        assertInstanceOf(RuntimeException.class, new EmailNotVerifiedException("Email not verified"));
    }

    // Verifies supports null message.
    @Test
    void supportsNullMessage() {
        assertNull(new EmailNotVerifiedException(null).getMessage());
    }

    // Verifies supports empty message.
    @Test
    void supportsEmptyMessage() {
        assertEquals("", new EmailNotVerifiedException("").getMessage());
    }

    // Verifies can be thrown and caught.
    @Test
    void canBeThrownAndCaught() {
        EmailNotVerifiedException thrown = assertThrows(EmailNotVerifiedException.class, () -> {
            throw new EmailNotVerifiedException("Unverified");
        });
        assertEquals("Unverified", thrown.getMessage());
    }
}

