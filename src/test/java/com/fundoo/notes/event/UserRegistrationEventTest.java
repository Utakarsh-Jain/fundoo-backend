package com.fundoo.notes.event;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : UserRegistrationEventTest
 * Description : Verifies UserRegistrationEvent record stores registration data.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class UserRegistrationEventTest {
    // Ensures constructor stores values.
    @Test void shouldCreateEventWithConstructor() {
        UserRegistrationEvent event = new UserRegistrationEvent(1L, "User", "u@e.com");
        assertEquals(1L, event.userId());
        assertEquals("u@e.com", event.email());
    }

    /* Verifies firstName accessor. */
    @Test void shouldReturnFirstName() {
        UserRegistrationEvent event = new UserRegistrationEvent(1L, "User", "u@e.com");
        assertEquals("User", event.firstName());
    }

    // Confirms equal records are equal.
    @Test void shouldMatchEqualEvents() {
        UserRegistrationEvent e1 = new UserRegistrationEvent(1L, "User", "u@e.com");
        UserRegistrationEvent e2 = new UserRegistrationEvent(1L, "User", "u@e.com");
        assertEquals(e1, e2); // inline: record equality
        assertEquals(e1.hashCode(), e2.hashCode());
    }

    /* Confirms different records are not equal. */
    @Test void shouldNotMatchDifferentEvents() {
        UserRegistrationEvent e1 = new UserRegistrationEvent(1L, "User", "u@e.com");
        UserRegistrationEvent e2 = new UserRegistrationEvent(2L, "User", "u@e.com");
        assertNotEquals(e1, e2);
    }

    // Verifies email accessor for another event.
    @Test void shouldReturnEmail() {
        UserRegistrationEvent event = new UserRegistrationEvent(9L, "X", "x@y.com");
        assertEquals("x@y.com", event.email());
        assertEquals(9L, event.userId());
    }
}