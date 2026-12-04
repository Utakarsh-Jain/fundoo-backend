package com.fundoo.notes.service;

/*
 * Class Name  : OtpServiceTest
 * Description : Tests OtpService behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class OtpServiceTest {

    // Verifies is interface with two declared methods.
    @Test
    void isInterfaceWithTwoDeclaredMethods() {
        assertTrue(OtpService.class.isInterface());
        assertEquals(2, OtpService.class.getDeclaredMethods().length);
    }

    // Verifies generate otp contract.
    @Test
    void generateOtpContract() {
        OtpService service = mock(OtpService.class);
        when(service.generateOtp("user@example.com")).thenReturn("123456");
        assertEquals("123456", service.generateOtp("user@example.com"));
    }

    // Verifies verify otp contract returns true for valid otp.
    @Test
    void verifyOtpContractReturnsTrueForValidOtp() {
        OtpService service = mock(OtpService.class);
        when(service.verifyOtp("user@example.com", "123456")).thenReturn(true);
        assertTrue(service.verifyOtp("user@example.com", "123456"));
    }

    // Verifies verify otp contract returns false for invalid otp.
    @Test
    void verifyOtpContractReturnsFalseForInvalidOtp() {
        OtpService service = mock(OtpService.class);
        when(service.verifyOtp("user@example.com", "000000")).thenReturn(false);
        assertFalse(service.verifyOtp("user@example.com", "000000"));
    }

    // Verifies declares expected return types.
    @Test
    void declaresExpectedReturnTypes() throws NoSuchMethodException {
        assertEquals(String.class, OtpService.class.getMethod("generateOtp", String.class).getReturnType());
        assertEquals(boolean.class, OtpService.class.getMethod("verifyOtp", String.class, String.class).getReturnType());
    }
}

