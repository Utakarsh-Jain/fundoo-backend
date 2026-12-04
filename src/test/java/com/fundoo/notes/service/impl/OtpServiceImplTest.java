package com.fundoo.notes.service.impl;

/*
 * Class Name  : OtpServiceImplTest
 * Description : Tests OtpServiceImpl behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fundoo.notes.service.RedisService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OtpServiceImplTest {

    @Mock
    private RedisService redisService;

    private OtpServiceImpl otpService;

    @BeforeEach
    void setUp() {
        otpService = new OtpServiceImpl(redisService);
        ReflectionTestUtils.setField(otpService, "otpExpiration", 300L);
    }

    // Verifies generates six digit otp and saves in redis.
    @Test
    void generatesSixDigitOtpAndSavesInRedis() {
        String otp = otpService.generateOtp("user@example.com");

        assertEquals(6, otp.length());
        assertTrue(otp.matches("\\d{6}"));
        verify(redisService).save("OTP:user@example.com", otp, Duration.ofSeconds(300));
    }

    // Verifies verifies matching otp and deletes key.
    @Test
    void verifiesMatchingOtpAndDeletesKey() {
        when(redisService.get("OTP:user@example.com")).thenReturn("123456");

        boolean result = otpService.verifyOtp("user@example.com", "123456");

        assertTrue(result);
        verify(redisService).delete("OTP:user@example.com");
    }

    // Verifies returns false when otp is missing.
    @Test
    void returnsFalseWhenOtpIsMissing() {
        when(redisService.get("OTP:user@example.com")).thenReturn(null);

        boolean result = otpService.verifyOtp("user@example.com", "123456");

        assertFalse(result);
        verify(redisService, never()).delete("OTP:user@example.com");
    }

    // Verifies returns false when otp does not match.
    @Test
    void returnsFalseWhenOtpDoesNotMatch() {
        when(redisService.get("OTP:user@example.com")).thenReturn("654321");

        boolean result = otpService.verifyOtp("user@example.com", "123456");

        assertFalse(result);
        verify(redisService, never()).delete("OTP:user@example.com");
    }

    // Verifies generates different otps across calls with same email.
    @Test
    void generatesDifferentOtpsAcrossCallsWithSameEmail() {
        String first = otpService.generateOtp("user@example.com");
        String second = otpService.generateOtp("user@example.com");

        assertEquals(6, first.length());
        assertEquals(6, second.length());
        verify(redisService).save("OTP:user@example.com", first, Duration.ofSeconds(300));
        verify(redisService).save("OTP:user@example.com", second, Duration.ofSeconds(300));
    }
}

