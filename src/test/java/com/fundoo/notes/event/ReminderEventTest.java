package com.fundoo.notes.event;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : ReminderEventTest
 * Description : Verifies ReminderEvent record stores event data.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class ReminderEventTest {
    // Ensures constructor stores all fields.
    @Test void shouldCreateReminderEvent() {
        LocalDateTime time = LocalDateTime.now().plusHours(1);
        ReminderEvent event = new ReminderEvent(1L, 2L, "a@b.com", "Title", time);
        assertEquals(1L, event.userId());
        assertEquals(2L, event.noteId());
    }

    /* Verifies email and title accessors. */
    @Test void shouldReturnEmailAndTitle() {
        ReminderEvent event = new ReminderEvent(1L, 2L, "a@b.com", "Title", LocalDateTime.now());
        assertEquals("a@b.com", event.email());
        assertEquals("Title", event.title());
    }

    // Verifies reminder time accessor.
    @Test void shouldReturnReminderTime() {
        LocalDateTime time = LocalDateTime.now().plusDays(1);
        ReminderEvent event = new ReminderEvent(1L, 2L, "a@b.com", "Title", time);
        assertEquals(time, event.reminderTime());
    }

    /* Confirms equal records are equal. */
    @Test void shouldMatchEqualEvents() {
        LocalDateTime time = LocalDateTime.of(2026,1,1,10,0);
        ReminderEvent e1 = new ReminderEvent(1L,2L,"a@b.com","T",time);
        ReminderEvent e2 = new ReminderEvent(1L,2L,"a@b.com","T",time);
        assertEquals(e1, e2); // inline: record equality
        assertEquals(e1.hashCode(), e2.hashCode());
    }

    // Confirms different records are not equal.
    @Test void shouldNotMatchDifferentEvents() {
        LocalDateTime time = LocalDateTime.now();
        ReminderEvent e1 = new ReminderEvent(1L,2L,"a@b.com","T",time);
        ReminderEvent e2 = new ReminderEvent(9L,2L,"a@b.com","T",time);
        assertNotEquals(e1, e2);
    }
}