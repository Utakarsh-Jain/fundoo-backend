package com.fundoo.notes.service;

/*
 * Class Name  : PasswordServiceTest
 * Description : Tests PasswordService behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PasswordServiceTest {

    // Verifies is interface with two declared methods.
    @Test
    void isInterfaceWithTwoDeclaredMethods() {
        assertTrue(PasswordService.class.isInterface());
        assertEquals(2, PasswordService.class.getDeclaredMethods().length);
    }

    // Verifies encode password contract.
    @Test
    void encodePasswordContract() {
        PasswordService service = mock(PasswordService.class);
        when(service.encodePassword("raw")).thenReturn("encoded");
        assertEquals("encoded", service.encodePassword("raw"));
    }

    // Verifies matches password contract returns true.
    @Test
    void matchesPasswordContractReturnsTrue() {
        PasswordService service = mock(PasswordService.class);
        when(service.matchesPassword("raw", "encoded")).thenReturn(true);
        assertTrue(service.matchesPassword("raw", "encoded"));
    }

    // Verifies matches password contract returns false.
    @Test
    void matchesPasswordContractReturnsFalse() {
        PasswordService service = mock(PasswordService.class);
        when(service.matchesPassword("wrong", "encoded")).thenReturn(false);
        assertFalse(service.matchesPassword("wrong", "encoded"));
    }

    // Verifies declares expected return types.
    @Test
    void declaresExpectedReturnTypes() throws NoSuchMethodException {
        assertEquals(String.class, PasswordService.class.getMethod("encodePassword", String.class).getReturnType());
        assertEquals(boolean.class, PasswordService.class.getMethod("matchesPassword", String.class, String.class).getReturnType());
    }
}

