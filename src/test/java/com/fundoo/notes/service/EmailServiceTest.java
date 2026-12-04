package com.fundoo.notes.service;

/*
 * Class Name  : EmailServiceTest
 * Description : Tests EmailService behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class EmailServiceTest {

    // Verifies is interface with two declared methods.
    @Test
    void isInterfaceWithTwoDeclaredMethods() {
        assertTrue(EmailService.class.isInterface());
        assertEquals(2, EmailService.class.getDeclaredMethods().length);
    }

    // Verifies send verification email contract.
    @Test
    void sendVerificationEmailContract() {
        EmailService service = mock(EmailService.class);
        service.sendVerificationEmail("user@example.com", "verify-token");
        verify(service).sendVerificationEmail("user@example.com", "verify-token");
    }

    // Verifies send password reset email contract.
    @Test
    void sendPasswordResetEmailContract() {
        EmailService service = mock(EmailService.class);
        service.sendPasswordResetEmail("user@example.com", "reset-token");
        verify(service).sendPasswordResetEmail("user@example.com", "reset-token");
    }

    // Verifies declares void return type for send verification email.
    @Test
    void declaresVoidReturnTypeForSendVerificationEmail() throws NoSuchMethodException {
        assertEquals(void.class, EmailService.class.getMethod("sendVerificationEmail", String.class, String.class).getReturnType());
    }

    // Verifies declares void return type for send password reset email.
    @Test
    void declaresVoidReturnTypeForSendPasswordResetEmail() throws NoSuchMethodException {
        assertEquals(void.class, EmailService.class.getMethod("sendPasswordResetEmail", String.class, String.class).getReturnType());
    }
}

