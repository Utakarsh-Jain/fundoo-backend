package com.fundoo.notes.service.impl;

/*
 * Class Name  : RedisAuthTokenStoreTest
 * Description : Tests RedisAuthTokenStore behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fundoo.notes.service.RedisService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RedisAuthTokenStoreTest {

    @Mock
    private RedisService redisService;

    private RedisAuthTokenStore store;

    @BeforeEach
    void setUp() {
        store = new RedisAuthTokenStore(redisService, 86400L, 1800L);
    }

    // Verifies saves and consumes verification token.
    @Test
    void savesAndConsumesVerificationToken() {
        when(redisService.get("AUTH:VERIFY:token"))
                .thenReturn("user@example.com");

        store.saveVerificationToken("user@example.com", "token");
        String email = store.consumeVerificationToken("token");

        assertEquals("user@example.com", email);
        verify(redisService).save(
                "AUTH:VERIFY:token",
                "user@example.com",
                Duration.ofSeconds(86400)
        );
        verify(redisService).delete("AUTH:VERIFY:token");
    }

    // Verifies returns null for missing reset token.
    @Test
    void returnsNullForMissingResetToken() {
        String email = store.consumePasswordResetToken("missing");

        assertEquals(null, email);
        verify(redisService, never()).delete("AUTH:RESET:missing");
    }

    // Verifies saves password reset token with short expiry.
    @Test
    void savesPasswordResetTokenWithShortExpiry() {
        store.savePasswordResetToken("user@example.com", "reset-token");

        verify(redisService).save(
                "AUTH:RESET:reset-token",
                "user@example.com",
                Duration.ofSeconds(1800)
        );
    }

    // Verifies denies and checks jwt.
    @Test
    void deniesAndChecksJwt() {
        when(redisService.exists("AUTH:DENY:jwt")).thenReturn(true);

        store.denyJwt("jwt", Duration.ofSeconds(60));
        boolean denied = store.isJwtDenied("jwt");

        assertTrue(denied);
        verify(redisService).save(
                "AUTH:DENY:jwt",
                "revoked",
                Duration.ofSeconds(60)
        );

        when(redisService.exists("AUTH:DENY:other")).thenReturn(false);
        assertFalse(store.isJwtDenied("other"));
    }

    // Verifies returns null and does not delete when verification token is missing.
    @Test
    void returnsNullAndDoesNotDeleteWhenVerificationTokenIsMissing() {
        when(redisService.get("AUTH:VERIFY:missing")).thenReturn(null);

        assertEquals(null, store.consumeVerificationToken("missing"));
        verify(redisService, never()).delete("AUTH:VERIFY:missing");
    }
}

