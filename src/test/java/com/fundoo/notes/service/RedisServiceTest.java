package com.fundoo.notes.service;

import org.junit.jupiter.api.Test;
import java.lang.reflect.Modifier;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : RedisServiceTest
 * Description : Verifies RedisService contract declares cache operations.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class RedisServiceTest {
    // Confirms contract is an interface.
    @Test void shouldBeAnInterface() { assertTrue(RedisService.class.isInterface()); }

    // Ensures save method exists.
    @Test void shouldDeclareSaveMethod() throws Exception {
        assertNotNull(RedisService.class.getMethod("save", String.class, Object.class, java.time.Duration.class));
    }

    /* Ensures get and delete methods exist. */
    @Test void shouldDeclareGetAndDeleteMethods() throws Exception {
        assertNotNull(RedisService.class.getMethod("get", String.class));
        assertNotNull(RedisService.class.getMethod("delete", String.class));
    }

    // Ensures exists and setExpiry methods exist.
    @Test void shouldDeclareExistsAndSetExpiryMethods() throws Exception {
        assertEquals(boolean.class, RedisService.class.getMethod("exists", String.class).getReturnType());
        assertNotNull(RedisService.class.getMethod("setExpiry", String.class, long.class, java.util.concurrent.TimeUnit.class));
    }

    /* Verifies all methods are public abstract. */
    @Test void shouldExposeOnlyPublicAbstractMethods() {
        for (var m : RedisService.class.getDeclaredMethods()) { // inline: contract only
            assertTrue(Modifier.isPublic(m.getModifiers()));
            assertTrue(Modifier.isAbstract(m.getModifiers()));
        }
    }
}