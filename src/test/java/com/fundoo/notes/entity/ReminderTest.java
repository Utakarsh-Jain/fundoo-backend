package com.fundoo.notes.entity;

/*
 * Class Name  : ReminderTest
 * Description : Tests Reminder behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ReminderTest {

    // Verifies creates reminder with parameterized constructor.
    @Test
    void createsReminderWithParameterizedConstructor() {
        User user = new User("Utkarsh", "user@example.com", "secret");
        Note note = new Note("Title", "Desc", user);
        LocalDateTime time = LocalDateTime.now().plusDays(1);

        Reminder reminder = new Reminder(note, user, time);

        assertEquals(note, reminder.getNote());
        assertEquals(user, reminder.getUser());
        assertEquals(time, reminder.getReminderTime());
    }

    // Verifies sets and gets reminder fields.
    @Test
    void setsAndGetsReminderFields() {
        Reminder reminder = new Reminder();
        assertNull(reminder.getId());
        assertNull(reminder.getNote());
        assertNull(reminder.getUser());
        assertNull(reminder.getReminderTime());

        User user = new User();
        Note note = new Note();
        LocalDateTime time = LocalDateTime.of(2026, 12, 25, 9, 30);

        reminder.setId(8L);
        reminder.setUser(user);
        reminder.setNote(note);
        reminder.setReminderTime(time);

        assertEquals(8L, reminder.getId());
        assertEquals(user, reminder.getUser());
        assertEquals(note, reminder.getNote());
        assertEquals(time, reminder.getReminderTime());
    }

    // Verifies defaults to null fields with empty constructor.
    @Test
    void defaultsToNullFieldsWithEmptyConstructor() {
        Reminder reminder = new Reminder();
        assertNull(reminder.getId());
        assertNull(reminder.getReminderTime());
        assertNull(reminder.getUser());
        assertNull(reminder.getNote());
    }

    // Verifies updates reminder time via setter.
    @Test
    void updatesReminderTimeViaSetter() {
        Reminder reminder = new Reminder();
        LocalDateTime t = LocalDateTime.of(2026, 12, 31, 18, 0);
        reminder.setReminderTime(t);
        assertEquals(t, reminder.getReminderTime());
    }

    // Verifies updates associated note and user via setters.
    @Test
    void updatesAssociatedNoteAndUserViaSetters() {
        User u = new User("Utkarsh", "u@example.com", "p");
        Note n = new Note("Title", "Desc", u);
        Reminder reminder = new Reminder();
        reminder.setUser(u);
        reminder.setNote(n);
        assertEquals(u, reminder.getUser());
        assertEquals(n, reminder.getNote());
    }
}

