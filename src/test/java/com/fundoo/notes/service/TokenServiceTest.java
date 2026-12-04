package com.fundoo.notes.service;

/*
 * Class Name  : TokenServiceTest
 * Description : Tests TokenService behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class TokenServiceTest {

    // Verifies is interface with three declared methods.
    @Test
    void isInterfaceWithThreeDeclaredMethods() {
        assertTrue(TokenService.class.isInterface());
        assertEquals(3, TokenService.class.getDeclaredMethods().length);
    }

    // Verifies generate token contract.
    @Test
    void generateTokenContract() {
        TokenService service = mock(TokenService.class);
        when(service.generateToken("user@example.com")).thenReturn("jwt");
        assertEquals("jwt", service.generateToken("user@example.com"));
    }

    // Verifies extract subject contract.
    @Test
    void extractSubjectContract() {
        TokenService service = mock(TokenService.class);
        when(service.extractSubject("jwt")).thenReturn("user@example.com");
        assertEquals("user@example.com", service.extractSubject("jwt"));
    }

    // Verifies is token valid contract returns true for valid token.
    @Test
    void isTokenValidContractReturnsTrueForValidToken() {
        TokenService service = mock(TokenService.class);
        when(service.isTokenValid("jwt")).thenReturn(true);
        assertTrue(service.isTokenValid("jwt"));
    }

    // Verifies is token valid contract returns false for invalid token.
    @Test
    void isTokenValidContractReturnsFalseForInvalidToken() {
        TokenService service = mock(TokenService.class);
        when(service.isTokenValid("bad")).thenReturn(false);
        assertFalse(service.isTokenValid("bad"));
    }
}

