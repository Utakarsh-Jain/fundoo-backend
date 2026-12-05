package com.fundoo.notes.entity;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : ReminderTest
 * Description : Verifies Reminder entity constructors and accessors.
 * Author      : Utakarsh Jain
 * Date        : 26/11/2026
 */
class ReminderTest {
    // Stores constructor values.
    @Test void shouldStoreConstructorValues() { Note n=new Note(); User u=new User(); LocalDateTime t=LocalDateTime.now().plusHours(1); Reminder r=new Reminder(n,u,t); assertSame(n,r.getNote()); assertSame(u,r.getUser()); assertEquals(t,r.getReminderTime()); }
    /* Setters update fields. */
    @Test void shouldUpdateFieldsUsingSetters() { Reminder r=new Reminder(); Note n=new Note(); User u=new User(); LocalDateTime t=LocalDateTime.now().plusDays(1); r.setId(1L); r.setNote(n); r.setUser(u); r.setReminderTime(t); assertEquals(1L,r.getId()); assertEquals(t,r.getReminderTime()); }
    // Default constructor creates empty entity.
    @Test void shouldCreateEmptyReminder() { Reminder r=new Reminder(); assertNull(r.getId()); assertNull(r.getNote()); assertNull(r.getUser()); assertNull(r.getReminderTime()); }
    /* Allows changing reminder time. */
    @Test void shouldChangeReminderTime() { Reminder r=new Reminder(); LocalDateTime t=LocalDateTime.now().plusHours(2); r.setReminderTime(t); assertEquals(t,r.getReminderTime()); }
    // Allows changing note.
    @Test void shouldChangeNote() { Reminder r=new Reminder(); Note n=new Note(); r.setNote(n); assertSame(n,r.getNote()); } // inline: note ref
}
