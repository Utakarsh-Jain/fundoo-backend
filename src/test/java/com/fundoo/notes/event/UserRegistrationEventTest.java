package com.fundoo.notes.event;

/*
 * Class Name  : UserRegistrationEventTest
 * Description : Tests UserRegistrationEvent behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserRegistrationEventTest {

    // Verifies exposes record components.
    @Test
    void exposesRecordComponents() {
        UserRegistrationEvent event = new UserRegistrationEvent(10L, "Utkarsh", "user@example.com");

        assertEquals(10L, event.userId());
        assertEquals("Utkarsh", event.firstName());
        assertEquals("user@example.com", event.email());
    }

    // Verifies supports value equality for identical events.
    @Test
    void supportsValueEqualityForIdenticalEvents() {
        UserRegistrationEvent e1 = new UserRegistrationEvent(10L, "Utkarsh", "user@example.com");
        UserRegistrationEvent e2 = new UserRegistrationEvent(10L, "Utkarsh", "user@example.com");

        assertEquals(e1, e2);
        assertEquals(e1.hashCode(), e2.hashCode());
    }

    // Verifies distinguishes events with different emails.
    @Test
    void distinguishesEventsWithDifferentEmails() {
        UserRegistrationEvent e1 = new UserRegistrationEvent(10L, "Utkarsh", "a@example.com");
        UserRegistrationEvent e2 = new UserRegistrationEvent(10L, "Utkarsh", "b@example.com");

        assertNotEquals(e1, e2);
    }

    // Verifies includes components in to string.
    @Test
    void includesComponentsInToString() {
        UserRegistrationEvent event = new UserRegistrationEvent(10L, "Utkarsh", "user@example.com");
        String text = event.toString();

        assertTrue(text.contains("Utkarsh"));
        assertTrue(text.contains("user@example.com"));
    }

    // Verifies is java record type.
    @Test
    void isJavaRecordType() {
        assertTrue(UserRegistrationEvent.class.isRecord());
    }
}

