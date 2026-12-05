package com.fundoo.notes.controller;

import com.fundoo.notes.service.OtpService;
import com.fundoo.notes.service.RedisService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/*
 * Class Name  : RedisControllerTest
 * Description : Verifies RedisController endpoints for cache and OTP actions.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
@ExtendWith(MockitoExtension.class)
class RedisControllerTest {
    @Mock private RedisService redisService;
    @Mock private OtpService otpService;
    @InjectMocks private RedisController redisController;

    // Ensures save endpoint stores value and returns OK.
    @Test void shouldSaveValue() {
        var response = redisController.save("k", "v");
        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(redisService).save(eq("k"), eq("v"), any());
    }

    /* Returns stored value when key exists. */
    @Test void shouldGetValueWhenPresent() {
        when(redisService.get("k")).thenReturn("v");
        var response = redisController.get("k");
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("v", response.getBody().get("value"));
    }

    // Returns 404 when key is missing.
    @Test void shouldReturnNotFoundWhenMissing() {
        when(redisService.get("missing")).thenReturn(null);
        var response = redisController.get("missing");
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode()); // inline: missing key
    }

    /* Verifies OTP generation endpoint. */
    @Test void shouldGenerateOtp() {
        when(otpService.generateOtp("a@b.com")).thenReturn("123456");
        var response = redisController.generateOtp("a@b.com");
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("123456", response.getBody().get("otp"));
    }

    // Verifies OTP verify endpoint for invalid OTP.
    @Test void shouldRejectInvalidOtp() {
        when(otpService.verifyOtp("a@b.com", "000000")).thenReturn(false);
        var response = redisController.verifyOtp("a@b.com", "000000");
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }
}