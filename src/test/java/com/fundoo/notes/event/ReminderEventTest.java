package com.fundoo.notes.event;

/*
 * Class Name  : ReminderEventTest
 * Description : Tests ReminderEvent behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ReminderEventTest {

    private final LocalDateTime reminderTime = LocalDateTime.of(2026, 12, 10, 14, 30);

    // Verifies exposes record components.
    @Test
    void exposesRecordComponents() {
        ReminderEvent event = new ReminderEvent(1L, 2L, "user@example.com", "Call Alex", reminderTime);

        assertEquals(1L, event.userId());
        assertEquals(2L, event.noteId());
        assertEquals("user@example.com", event.email());
        assertEquals("Call Alex", event.title());
        assertEquals(reminderTime, event.reminderTime());
    }

    // Verifies supports value equality for identical events.
    @Test
    void supportsValueEqualityForIdenticalEvents() {
        ReminderEvent e1 = new ReminderEvent(1L, 2L, "user@example.com", "Call Alex", reminderTime);
        ReminderEvent e2 = new ReminderEvent(1L, 2L, "user@example.com", "Call Alex", reminderTime);

        assertEquals(e1, e2);
        assertEquals(e1.hashCode(), e2.hashCode());
    }

    // Verifies distinguishes events with different values.
    @Test
    void distinguishesEventsWithDifferentValues() {
        ReminderEvent e1 = new ReminderEvent(1L, 2L, "user@example.com", "Call Alex", reminderTime);
        ReminderEvent e2 = new ReminderEvent(1L, 3L, "user@example.com", "Other", reminderTime);

        assertNotEquals(e1, e2);
    }

    // Verifies includes components in to string.
    @Test
    void includesComponentsInToString() {
        ReminderEvent event = new ReminderEvent(1L, 2L, "user@example.com", "Call Alex", reminderTime);
        String text = event.toString();

        assertTrue(text.contains("user@example.com"));
        assertTrue(text.contains("Call Alex"));
    }

    // Verifies is java record type.
    @Test
    void isJavaRecordType() {
        assertTrue(ReminderEvent.class.isRecord());
    }
}

