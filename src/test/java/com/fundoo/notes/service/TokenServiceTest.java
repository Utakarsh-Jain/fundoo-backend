package com.fundoo.notes.service;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : TokenServiceTest
 * Description : Verifies the TokenService contract by checking
 *               token generation and validation operations.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class TokenServiceTest {

    // Confirms the token contract is modeled as an interface.
    @Test
    void shouldBeAnInterface() {
        assertTrue(TokenService.class.isInterface());
    }

    // Ensures a token generation operation is available for subjects.
    @Test
    void shouldDeclareGenerateTokenMethod() throws Exception {
        Method method = TokenService.class.getMethod("generateToken", String.class);

        assertEquals(String.class, method.getReturnType());
    }

    // Ensures subject extraction is available for verified tokens.
    @Test
    void shouldDeclareExtractSubjectMethod() throws Exception {
        Method method = TokenService.class.getMethod("extractSubject", String.class);

        assertEquals(String.class, method.getReturnType());
    }

    // Ensures token validity checks are part of the service contract.
    @Test
    void shouldDeclareIsTokenValidMethod() throws Exception {
        Method method = TokenService.class.getMethod("isTokenValid", String.class);

        assertEquals(boolean.class, method.getReturnType());
    }

    /*
     * Verifies the contract size stays stable so callers can rely
     * on the intended JWT-related operations only.
     */
    @Test
    void shouldDeclareExactlyThreeMethods() {
        Method[] methods = TokenService.class.getDeclaredMethods();

        assertEquals(3, methods.length);
        for (Method method : methods) {
            // inline: every contract method must remain public and abstract
            assertTrue(Modifier.isPublic(method.getModifiers()));
            assertTrue(Modifier.isAbstract(method.getModifiers()));
        }
    }
}
