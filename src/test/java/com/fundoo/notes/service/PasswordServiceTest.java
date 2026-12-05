package com.fundoo.notes.service;

import org.junit.jupiter.api.Test;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : PasswordServiceTest
 * Description : Verifies PasswordService contract methods exist.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class PasswordServiceTest {
    // Confirms contract is an interface.
    @Test void shouldBeAnInterface() { assertTrue(PasswordService.class.isInterface()); }

    // Ensures encodePassword method is declared.
    @Test void shouldDeclareEncodePasswordMethod() throws Exception {
        Method m = PasswordService.class.getMethod("encodePassword", String.class);
        assertEquals(String.class, m.getReturnType());
    }

    /* Ensures matchesPassword method is declared. */
    @Test void shouldDeclareMatchesPasswordMethod() throws Exception {
        Method m = PasswordService.class.getMethod("matchesPassword", String.class, String.class);
        assertEquals(boolean.class, m.getReturnType());
    }

    // Verifies only two methods are exposed.
    @Test void shouldDeclareExactlyTwoMethods() {
        assertEquals(2, PasswordService.class.getDeclaredMethods().length); // inline: stable API
    }

    /* Confirms methods are public abstract contract methods. */
    @Test void shouldExposePublicAbstractMethods() throws Exception {
        Method m = PasswordService.class.getMethod("encodePassword", String.class);
        assertTrue(Modifier.isPublic(m.getModifiers()));
        assertTrue(Modifier.isAbstract(m.getModifiers()));
    }
}