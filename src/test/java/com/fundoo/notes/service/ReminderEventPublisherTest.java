package com.fundoo.notes.service;

import com.fundoo.notes.event.ReminderEvent;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Modifier;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : ReminderEventPublisherTest
 * Description : Verifies ReminderEventPublisher contract for publishing reminders.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class ReminderEventPublisherTest {
    // Confirms contract is an interface.
    @Test void shouldBeAnInterface() { assertTrue(ReminderEventPublisher.class.isInterface()); }

    // Ensures publish method exists.
    @Test void shouldDeclarePublishMethod() throws Exception {
        var m = ReminderEventPublisher.class.getMethod("publish", ReminderEvent.class);
        assertEquals(void.class, m.getReturnType());
    }

    /* Verifies only one method is declared. */
    @Test void shouldDeclareExactlyOneMethod() {
        assertEquals(1, ReminderEventPublisher.class.getDeclaredMethods().length);
    }

    // Confirms method is public abstract.
    @Test void shouldExposePublicAbstractMethod() throws Exception {
        var m = ReminderEventPublisher.class.getMethod("publish", ReminderEvent.class);
        assertTrue(Modifier.isPublic(m.getModifiers()));
        assertTrue(Modifier.isAbstract(m.getModifiers()));
    }

    /* Ensures parameter type is ReminderEvent. */
    @Test void shouldAcceptReminderEventParameter() throws Exception {
        var m = ReminderEventPublisher.class.getMethod("publish", ReminderEvent.class);
        assertEquals(ReminderEvent.class, m.getParameterTypes()[0]); // inline: single param
    }
}