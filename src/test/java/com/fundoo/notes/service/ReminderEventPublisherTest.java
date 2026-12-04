package com.fundoo.notes.service;

/*
 * Class Name  : ReminderEventPublisherTest
 * Description : Tests ReminderEventPublisher behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fundoo.notes.event.ReminderEvent;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

class ReminderEventPublisherTest {

    // Verifies is interface with one declared method.
    @Test
    void isInterfaceWithOneDeclaredMethod() {
        assertTrue(ReminderEventPublisher.class.isInterface());
        assertEquals(1, ReminderEventPublisher.class.getDeclaredMethods().length);
    }

    // Verifies publish contract accepts reminder event.
    @Test
    void publishContractAcceptsReminderEvent() {
        ReminderEventPublisher publisher = mock(ReminderEventPublisher.class);
        ReminderEvent event = new ReminderEvent(1L, 2L, "user@example.com", "Title", LocalDateTime.now().plusHours(1));
        publisher.publish(event);
        verify(publisher).publish(event);
    }

    // Verifies publish contract supports multiple invocations.
    @Test
    void publishContractSupportsMultipleInvocations() {
        ReminderEventPublisher publisher = mock(ReminderEventPublisher.class);
        ReminderEvent e1 = new ReminderEvent(1L, 2L, "a@example.com", "A", LocalDateTime.now().plusHours(1));
        ReminderEvent e2 = new ReminderEvent(1L, 3L, "b@example.com", "B", LocalDateTime.now().plusHours(2));

        publisher.publish(e1);
        publisher.publish(e2);

        verify(publisher, times(1)).publish(e1);
        verify(publisher, times(1)).publish(e2);
    }

    // Verifies declares void return type for publish.
    @Test
    void declaresVoidReturnTypeForPublish() throws NoSuchMethodException {
        assertEquals(void.class, ReminderEventPublisher.class.getMethod("publish", ReminderEvent.class).getReturnType());
    }

    // Verifies resides in service package.
    @Test
    void residesInServicePackage() {
        assertEquals("com.fundoo.notes.service", ReminderEventPublisher.class.getPackageName());
    }
}

