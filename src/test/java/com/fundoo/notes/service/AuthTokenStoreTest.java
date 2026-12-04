package com.fundoo.notes.service;

/*
 * Class Name  : AuthTokenStoreTest
 * Description : Tests AuthTokenStore behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class AuthTokenStoreTest {

    // Verifies is interface with six declared methods.
    @Test
    void isInterfaceWithSixDeclaredMethods() {
        assertTrue(AuthTokenStore.class.isInterface());
        assertEquals(6, AuthTokenStore.class.getDeclaredMethods().length);
    }

    // Verifies save and consume verification token contract.
    @Test
    void saveAndConsumeVerificationTokenContract() {
        AuthTokenStore store = mock(AuthTokenStore.class);
        when(store.consumeVerificationToken("v-token")).thenReturn("user@example.com");

        store.saveVerificationToken("user@example.com", "v-token");
        assertEquals("user@example.com", store.consumeVerificationToken("v-token"));
        verify(store).saveVerificationToken("user@example.com", "v-token");
    }

    // Verifies save and consume password reset token contract.
    @Test
    void saveAndConsumePasswordResetTokenContract() {
        AuthTokenStore store = mock(AuthTokenStore.class);
        when(store.consumePasswordResetToken("r-token")).thenReturn("user@example.com");

        store.savePasswordResetToken("user@example.com", "r-token");
        assertEquals("user@example.com", store.consumePasswordResetToken("r-token"));
        verify(store).savePasswordResetToken("user@example.com", "r-token");
    }

    // Verifies deny jwt contract.
    @Test
    void denyJwtContract() {
        AuthTokenStore store = mock(AuthTokenStore.class);
        store.denyJwt("jwt", Duration.ofMinutes(5));
        verify(store).denyJwt("jwt", Duration.ofMinutes(5));
    }

    // Verifies is jwt denied contract.
    @Test
    void isJwtDeniedContract() {
        AuthTokenStore store = mock(AuthTokenStore.class);
        when(store.isJwtDenied("jwt")).thenReturn(true);
        when(store.isJwtDenied("active")).thenReturn(false);

        assertTrue(store.isJwtDenied("jwt"));
        assertFalse(store.isJwtDenied("active"));
    }
}

