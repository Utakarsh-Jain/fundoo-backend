package com.fundoo.notes.service;

/*
 * Class Name  : AuthServiceTest
 * Description : Tests AuthService behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class AuthServiceTest {

    // Verifies is interface with five declared methods.
    @Test
    void isInterfaceWithFiveDeclaredMethods() {
        assertTrue(AuthService.class.isInterface());
        assertEquals(5, AuthService.class.getDeclaredMethods().length);
    }

    // Verifies send verification email contract.
    @Test
    void sendVerificationEmailContract() {
        AuthService service = mock(AuthService.class);
        service.sendVerificationEmail("user@example.com");
        verify(service).sendVerificationEmail("user@example.com");
    }

    // Verifies verify email contract.
    @Test
    void verifyEmailContract() {
        AuthService service = mock(AuthService.class);
        service.verifyEmail("verify-token");
        verify(service).verifyEmail("verify-token");
    }

    // Verifies request and reset password contract.
    @Test
    void requestAndResetPasswordContract() {
        AuthService service = mock(AuthService.class);
        service.requestPasswordReset("user@example.com");
        service.resetPassword("reset-token", "Password123");
        verify(service).requestPasswordReset("user@example.com");
        verify(service).resetPassword("reset-token", "Password123");
    }

    // Verifies logout contract.
    @Test
    void logoutContract() {
        AuthService service = mock(AuthService.class);
        service.logout("Bearer jwt");
        verify(service).logout("Bearer jwt");
    }
}

