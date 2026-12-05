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
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
/*
 * Class Name  : OtpServiceImplTest
 * Description : Verifies OTP generation and verification using Redis.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
@ExtendWith(MockitoExtension.class)
class OtpServiceImplTest {
    @Mock private RedisService redisService; // mock redis
    @InjectMocks private OtpServiceImpl otpService;

    // Generates 6-digit OTP and stores it.
    @Test void shouldGenerateSixDigitOtp() {
        ReflectionTestUtils.setField(otpService, "otpExpiration", 300L);
        String otp = otpService.generateOtp("u@e.com");
        assertNotNull(otp); assertEquals(6, otp.length()); assertTrue(otp.matches("\\d{6}"));
        verify(redisService).save(eq("OTP:u@e.com"), eq(otp), any(Duration.class));
    }
    /* Verifies matching OTP and deletes it. */
    @Test void shouldVerifyMatchingOtp() {
        when(redisService.get("OTP:u@e.com")).thenReturn("123456");
        assertTrue(otpService.verifyOtp("u@e.com", "123456"));
        verify(redisService).delete("OTP:u@e.com");
    }
    // Rejects missing OTP.
    @Test void shouldRejectMissingOtp() {
        when(redisService.get("OTP:u@e.com")).thenReturn(null);
        assertFalse(otpService.verifyOtp("u@e.com", "123456"));
        verify(redisService, never()).delete(anyString());
    }
    /* Rejects mismatched OTP. */
    @Test void shouldRejectMismatchedOtp() {
        when(redisService.get("OTP:u@e.com")).thenReturn("654321");
        assertFalse(otpService.verifyOtp("u@e.com", "123456"));
        verify(redisService, never()).delete(anyString());
    }
    // Generates different-looking numeric OTP format.
    @Test void shouldStoreOtpWithConfiguredDuration() {
        ReflectionTestUtils.setField(otpService, "otpExpiration", 120L);
        otpService.generateOtp("a@b.com");
        verify(redisService).save(eq("OTP:a@b.com"), anyString(), eq(Duration.ofSeconds(120L))); // inline: duration
    }
}
