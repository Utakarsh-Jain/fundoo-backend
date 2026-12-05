package com.fundoo.notes.service;

import org.junit.jupiter.api.Test;
import java.lang.reflect.Modifier;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : OtpServiceTest
 * Description : Verifies OtpService contract for OTP generation and verification.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class OtpServiceTest {
    // Confirms contract is an interface.
    @Test void shouldBeAnInterface() { assertTrue(OtpService.class.isInterface()); }

    // Ensures generateOtp method exists.
    @Test void shouldDeclareGenerateOtpMethod() throws Exception {
        var m = OtpService.class.getMethod("generateOtp", String.class);
        assertEquals(String.class, m.getReturnType());
    }

    /* Ensures verifyOtp method exists. */
    @Test void shouldDeclareVerifyOtpMethod() throws Exception {
        var m = OtpService.class.getMethod("verifyOtp", String.class, String.class);
        assertEquals(boolean.class, m.getReturnType());
    }

    // Verifies exactly two methods are declared.
    @Test void shouldDeclareExactlyTwoMethods() {
        assertEquals(2, OtpService.class.getDeclaredMethods().length); // inline: small contract
    }

    /* Confirms methods are public abstract. */
    @Test void shouldExposePublicAbstractMethods() {
        for (var m : OtpService.class.getDeclaredMethods()) {
            assertTrue(Modifier.isPublic(m.getModifiers()));
            assertTrue(Modifier.isAbstract(m.getModifiers()));
        }
    }
}