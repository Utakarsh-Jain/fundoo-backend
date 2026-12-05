package com.fundoo.notes.service.impl;

import com.fundoo.notes.service.RedisService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/*
 * Class Name  : OtpServiceImplTest
 * Description : Verifies OTP generation and verification using Redis storage.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
@ExtendWith(MockitoExtension.class)
class OtpServiceImplTest {
    @Mock private RedisService redisService;
    @InjectMocks private OtpServiceImpl otpService;

    // Ensures generated OTP is 6 digits and stored in Redis.
    @Test void shouldGenerateSixDigitOtp() {
        ReflectionTestUtils.setField(otpService, "otpExpiration", 300L);
        String otp = otpService.generateOtp("a@b.com");
        assertNotNull(otp);
        assertEquals(6, otp.length());
        verify(redisService).save(eq("OTP:a@b.com"), eq(otp), any(Duration.class));
    }

    /* Verifies OTP is numeric. */
    @Test void shouldGenerateNumericOtp() {
        ReflectionTestUtils.setField(otpService, "otpExpiration", 300L);
        String otp = otpService.generateOtp("a@b.com");
        assertTrue(otp.matches("\\d{6}")); // inline: 6 digits only
    }

    // Returns true and deletes OTP when value matches.
    @Test void shouldVerifyMatchingOtp() {
        when(redisService.get("OTP:a@b.com")).thenReturn("123456");
        boolean result = otpService.verifyOtp("a@b.com", "123456");
        assertTrue(result);
        verify(redisService).delete("OTP:a@b.com");
    }

    /* Returns false when OTP does not match. */
    @Test void shouldRejectNonMatchingOtp() {
        when(redisService.get("OTP:a@b.com")).thenReturn("123456");
        assertFalse(otpService.verifyOtp("a@b.com", "000000"));
        verify(redisService, never()).delete("OTP:a@b.com");
    }

    // Returns false when OTP is missing/expired.
    @Test void shouldRejectMissingOtp() {
        when(redisService.get("OTP:a@b.com")).thenReturn(null);
        assertFalse(otpService.verifyOtp("a@b.com", "123456"));
    }
}