package com.fundoo.notes.controller;

/*
 * Class Name  : RedisControllerTest
 * Description : Tests RedisController behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fundoo.notes.service.OtpService;
import com.fundoo.notes.service.RedisService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.Duration;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class RedisControllerTest {

    @Mock
    private RedisService redisService;

    @Mock
    private OtpService otpService;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(new RedisController(redisService, otpService))
                .build();
    }

    // Verifies saves value in redis.
    @Test
    void savesValueInRedis() throws Exception {
        mockMvc.perform(post("/api/redis/save")
                        .param("key", "sampleKey")
                        .param("value", "sampleValue"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Data saved successfully"));

        verify(redisService).save("sampleKey", "sampleValue", Duration.ofMinutes(10));
    }

    // Verifies gets value from redis when present.
    @Test
    void getsValueFromRedisWhenPresent() throws Exception {
        when(redisService.get("sampleKey")).thenReturn("sampleValue");

        mockMvc.perform(get("/api/redis/get/sampleKey"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.key").value("sampleKey"))
                .andExpect(jsonPath("$.value").value("sampleValue"));
    }

    // Verifies returns not found when redis key is missing.
    @Test
    void returnsNotFoundWhenRedisKeyIsMissing() throws Exception {
        when(redisService.get("missingKey")).thenReturn(null);

        mockMvc.perform(get("/api/redis/get/missingKey"))
                .andExpect(status().isNotFound());
    }

    // Verifies deletes value from redis.
    @Test
    void deletesValueFromRedis() throws Exception {
        mockMvc.perform(delete("/api/redis/delete/sampleKey"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Data deleted successfully"));

        verify(redisService).delete("sampleKey");
    }

    // Verifies generates otp.
    @Test
    void generatesOtp() throws Exception {
        when(otpService.generateOtp("user@example.com")).thenReturn("123456");

        mockMvc.perform(post("/api/redis/otp/generate")
                        .param("email", "user@example.com"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("user@example.com"))
                .andExpect(jsonPath("$.otp").value("123456"));
    }

    // Verifies verifies valid otp.
    @Test
    void verifiesValidOtp() throws Exception {
        when(otpService.verifyOtp("user@example.com", "123456")).thenReturn(true);

        mockMvc.perform(post("/api/redis/otp/verify")
                        .param("email", "user@example.com")
                        .param("otp", "123456"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("OTP verified successfully"));
    }

    // Verifies rejects invalid otp.
    @Test
    void rejectsInvalidOtp() throws Exception {
        when(otpService.verifyOtp("user@example.com", "000000")).thenReturn(false);

        mockMvc.perform(post("/api/redis/otp/verify")
                        .param("email", "user@example.com")
                        .param("otp", "000000"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Invalid or expired OTP"));
    }
}

