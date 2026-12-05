package com.fundoo.notes.service;

import org.junit.jupiter.api.Test;
import java.lang.reflect.Modifier;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : TokenServiceTest
 * Description : Verifies TokenService contract for JWT operations.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class TokenServiceTest {
    // Confirms contract is an interface.
    @Test void shouldBeAnInterface() { assertTrue(TokenService.class.isInterface()); }

    // Ensures generateToken method exists.
    @Test void shouldDeclareGenerateTokenMethod() throws Exception {
        assertEquals(String.class, TokenService.class.getMethod("generateToken", String.class).getReturnType());
    }

    /* Ensures extractSubject method exists. */
    @Test void shouldDeclareExtractSubjectMethod() throws Exception {
        assertEquals(String.class, TokenService.class.getMethod("extractSubject", String.class).getReturnType());
    }

    // Ensures token validation method exists.
    @Test void shouldDeclareIsTokenValidMethod() throws Exception {
        assertEquals(boolean.class, TokenService.class.getMethod("isTokenValid", String.class).getReturnType());
    }

    /* Verifies exactly three public abstract methods are declared. */
    @Test void shouldDeclareExactlyThreePublicAbstractMethods() {
        assertEquals(3, TokenService.class.getDeclaredMethods().length);
        for (var m : TokenService.class.getDeclaredMethods()) { // inline: check each method
            assertTrue(Modifier.isPublic(m.getModifiers()));
            assertTrue(Modifier.isAbstract(m.getModifiers()));
        }
    }
}