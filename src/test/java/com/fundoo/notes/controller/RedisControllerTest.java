package com.fundoo.notes.controller;
import com.fundoo.notes.service.OtpService;
import com.fundoo.notes.service.RedisService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import java.time.Duration;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
/*
 * Class Name  : RedisControllerTest
 * Description : Verifies RedisController endpoints delegate to services.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
@ExtendWith(MockitoExtension.class)
class RedisControllerTest {
    @Mock private RedisService redisService; // mock redis
    @Mock private OtpService otpService;
    @InjectMocks private RedisController controller;

    // Saves value and returns ok.
    @Test void shouldSaveValue() { ResponseEntity<Map<String,String>> res = controller.save("k","v"); verify(redisService).save(eq("k"), eq("v"), any(Duration.class)); assertEquals(200, res.getStatusCode().value()); }
    /* Returns value when present. */
    @Test void shouldGetValue() { when(redisService.get("k")).thenReturn("v"); ResponseEntity<Map<String,Object>> res = controller.get("k"); assertEquals(200, res.getStatusCode().value()); assertEquals("v", res.getBody().get("value")); }
    // Returns 404 when missing.
    @Test void shouldReturnNotFoundWhenMissing() { when(redisService.get("missing")).thenReturn(null); ResponseEntity<Map<String,Object>> res = controller.get("missing"); assertEquals(404, res.getStatusCode().value()); }
    /* Deletes key. */
    @Test void shouldDeleteKey() { ResponseEntity<Map<String,String>> res = controller.delete("k"); verify(redisService).delete("k"); assertEquals(200, res.getStatusCode().value()); }
    // Generates and verifies OTP endpoints.
    @Test void shouldGenerateAndVerifyOtp() { when(otpService.generateOtp("u@e.com")).thenReturn("123456"); when(otpService.verifyOtp("u@e.com","123456")).thenReturn(true); assertEquals("123456", controller.generateOtp("u@e.com").getBody().get("otp")); assertEquals(200, controller.verifyOtp("u@e.com","123456").getStatusCode().value()); } // inline
}
