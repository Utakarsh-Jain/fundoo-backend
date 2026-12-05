package com.fundoo.notes.service;

import org.junit.jupiter.api.Test;
import java.lang.reflect.Modifier;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : NoteServiceTest
 * Description : Verifies NoteService contract exposes note operations.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class NoteServiceTest {
    // Confirms contract is an interface.
    @Test void shouldBeAnInterface() { assertTrue(NoteService.class.isInterface()); }

    // Ensures service declares methods.
    @Test void shouldDeclareAtLeastOneMethod() {
        assertTrue(NoteService.class.getDeclaredMethods().length > 0);
    }

    /* Ensures all declared methods are public abstract. */
    @Test void shouldExposePublicAbstractMethods() {
        for (var m : NoteService.class.getDeclaredMethods()) {
            assertTrue(Modifier.isPublic(m.getModifiers()));
            assertTrue(Modifier.isAbstract(m.getModifiers()));
        }
    }

    // Verifies package name is correct.
    @Test void shouldBeInServicePackage() {
        assertEquals("com.fundoo.notes.service", NoteService.class.getPackageName());
    }

    /* Confirms it is not an annotation or enum. */
    @Test void shouldBePlainInterfaceType() {
        assertFalse(NoteService.class.isAnnotation());
        assertFalse(NoteService.class.isEnum()); // inline: plain contract
    }
}