package com.fundoo.notes.service;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : PasswordServiceTest
 * Description : Verifies the PasswordService contract by checking
 *               that required password operations are declared.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class PasswordServiceTest {

    // Confirms the contract is modeled as an interface.
    @Test
    void shouldBeAnInterface() {
        assertTrue(PasswordService.class.isInterface());
    }

    // Ensures the encode operation exists for hashing raw passwords.
    @Test
    void shouldDeclareEncodePasswordMethod() throws Exception {
        Method method = PasswordService.class.getMethod("encodePassword", String.class);

        assertEquals(String.class, method.getReturnType());
    }

    // Ensures the match operation exists for credential verification.
    @Test
    void shouldDeclareMatchesPasswordMethod() throws Exception {
        Method method = PasswordService.class.getMethod(
                "matchesPassword", String.class, String.class); // inline: raw + encoded args

        assertEquals(boolean.class, method.getReturnType());
    }

    /* 
     * Verifies the contract exposes exactly the expected operations,
     * preventing accidental API drift.
     */
    @Test
    void shouldDeclareExactlyTwoMethods() {
        Method[] methods = PasswordService.class.getDeclaredMethods();

        assertEquals(2, methods.length);
    }

    // Confirms declared methods are public abstract contract methods.
    @Test
    void shouldExposePublicAbstractMethods() throws Exception {
        Method method = PasswordService.class.getMethod("encodePassword", String.class);

        assertTrue(Modifier.isPublic(method.getModifiers()));
        assertTrue(Modifier.isAbstract(method.getModifiers()));
    }
}
