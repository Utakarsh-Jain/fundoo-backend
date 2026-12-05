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
    // Stores constructor values.
    @Test void shouldStoreValues() { LocalDateTime t=LocalDateTime.now().plusHours(1); ReminderEvent e=new ReminderEvent(1L,2L,"u@e.com","Title",t); assertEquals(1L,e.userId()); assertEquals(2L,e.noteId()); }
    /* Stores email/title/time. */
    @Test void shouldStoreEmailTitleAndTime() { LocalDateTime t=LocalDateTime.now().plusHours(1); ReminderEvent e=new ReminderEvent(1L,2L,"u@e.com","Title",t); assertEquals("u@e.com",e.email()); assertEquals("Title",e.title()); assertEquals(t,e.reminderTime()); }
    // Equality for same values.
    @Test void shouldMatchEqualEvents() { LocalDateTime t=LocalDateTime.now().plusHours(1); ReminderEvent a=new ReminderEvent(1L,2L,"u@e.com","Title",t); ReminderEvent b=new ReminderEvent(1L,2L,"u@e.com","Title",t); assertEquals(a,b); }
    /* Inequality for different values. */
    @Test void shouldNotMatchDifferentEvents() { LocalDateTime t=LocalDateTime.now().plusHours(1); assertNotEquals(new ReminderEvent(1L,2L,"u@e.com","A",t), new ReminderEvent(1L,2L,"u@e.com","B",t)); }
    // Handles nulls.
    @Test void shouldAllowNullFields() { ReminderEvent e=new ReminderEvent(null,null,null,null,null); assertNull(e.userId()); assertNull(e.email()); } // inline
}
