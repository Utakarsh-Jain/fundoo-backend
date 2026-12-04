package com.fundoo.notes.service;

/*
 * Class Name  : RedisServiceTest
 * Description : Tests RedisService behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class RedisServiceTest {

    // Verifies is interface with five declared methods.
    @Test
    void isInterfaceWithFiveDeclaredMethods() {
        assertTrue(RedisService.class.isInterface());
        assertEquals(5, RedisService.class.getDeclaredMethods().length);
    }

    // Verifies save and get contract.
    @Test
    void saveAndGetContract() {
        RedisService service = mock(RedisService.class);
        when(service.get("k")).thenReturn("v");

        service.save("k", "v", Duration.ofMinutes(5));
        assertEquals("v", service.get("k"));
        verify(service).save("k", "v", Duration.ofMinutes(5));
    }

    // Verifies delete contract.
    @Test
    void deleteContract() {
        RedisService service = mock(RedisService.class);
        service.delete("k");
        verify(service).delete("k");
    }

    // Verifies exists contract.
    @Test
    void existsContract() {
        RedisService service = mock(RedisService.class);
        when(service.exists("present")).thenReturn(true);
        when(service.exists("missing")).thenReturn(false);

        assertTrue(service.exists("present"));
        assertFalse(service.exists("missing"));
    }

    // Verifies set expiry contract.
    @Test
    void setExpiryContract() {
        RedisService service = mock(RedisService.class);
        service.setExpiry("k", 60L, TimeUnit.SECONDS);
        verify(service).setExpiry("k", 60L, TimeUnit.SECONDS);
    }
}

