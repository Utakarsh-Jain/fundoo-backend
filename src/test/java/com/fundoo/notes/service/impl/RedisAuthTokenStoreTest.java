package com.fundoo.notes.service.impl;
import com.fundoo.notes.service.RedisService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
/*
 * Class Name  : RedisAuthTokenStoreTest
 * Description : Verifies token storage, consumption, and denylist behavior.
 * Author      : Utakarsh Jain
 * Date        : 26/11/2026
 */
class RedisAuthTokenStoreTest {
    private RedisService redisService; // mock
    private RedisAuthTokenStore store;
    @BeforeEach void setUp() { redisService = mock(RedisService.class); store = new RedisAuthTokenStore(redisService, 3600L, 900L); }

    // Saves verification token.
    @Test void shouldSaveVerificationToken() { store.saveVerificationToken("u@e.com","tok"); verify(redisService).save(eq("AUTH:VERIFY:tok"), eq("u@e.com"), any(Duration.class)); }
    /* Consumes verification token and deletes it. */
    @Test void shouldConsumeVerificationToken() { when(redisService.get("AUTH:VERIFY:tok")).thenReturn("u@e.com"); assertEquals("u@e.com", store.consumeVerificationToken("tok")); verify(redisService).delete("AUTH:VERIFY:tok"); }
    // Returns null for missing reset token.
    @Test void shouldReturnNullForMissingResetToken() { when(redisService.get("AUTH:RESET:tok")).thenReturn(null); assertNull(store.consumePasswordResetToken("tok")); verify(redisService, never()).delete(anyString()); }
    /* Saves password reset token. */
    @Test void shouldSavePasswordResetToken() { store.savePasswordResetToken("u@e.com","rtok"); verify(redisService).save(eq("AUTH:RESET:rtok"), eq("u@e.com"), any(Duration.class)); }
    // Denies JWT and checks denylist.
    @Test void shouldDenyAndCheckJwt() { store.denyJwt("jwt", Duration.ofMinutes(5)); verify(redisService).save("AUTH:DENY:jwt","revoked", Duration.ofMinutes(5)); when(redisService.exists("AUTH:DENY:jwt")).thenReturn(true); assertTrue(store.isJwtDenied("jwt")); } // inline
}
