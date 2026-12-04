package com.fundoo.notes.service;

/*
 * Class Name  : UserRegistrationEventPublisherTest
 * Description : Tests UserRegistrationEventPublisher behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fundoo.notes.event.UserRegistrationEvent;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

class UserRegistrationEventPublisherTest {

    // Verifies is interface with one declared method.
    @Test
    void isInterfaceWithOneDeclaredMethod() {
        assertTrue(UserRegistrationEventPublisher.class.isInterface());
        assertEquals(1, UserRegistrationEventPublisher.class.getDeclaredMethods().length);
    }

    // Verifies publish contract accepts user registration event.
    @Test
    void publishContractAcceptsUserRegistrationEvent() {
        UserRegistrationEventPublisher publisher = mock(UserRegistrationEventPublisher.class);
        UserRegistrationEvent event = new UserRegistrationEvent(1L, "Utkarsh", "user@example.com");
        publisher.publish(event);
        verify(publisher).publish(event);
    }

    // Verifies publish contract supports multiple invocations.
    @Test
    void publishContractSupportsMultipleInvocations() {
        UserRegistrationEventPublisher publisher = mock(UserRegistrationEventPublisher.class);
        UserRegistrationEvent e1 = new UserRegistrationEvent(1L, "A", "a@example.com");
        UserRegistrationEvent e2 = new UserRegistrationEvent(2L, "B", "b@example.com");

        publisher.publish(e1);
        publisher.publish(e2);

        verify(publisher, times(1)).publish(e1);
        verify(publisher, times(1)).publish(e2);
    }

    // Verifies declares void return type for publish.
    @Test
    void declaresVoidReturnTypeForPublish() throws NoSuchMethodException {
        assertEquals(void.class, UserRegistrationEventPublisher.class.getMethod("publish", UserRegistrationEvent.class).getReturnType());
    }

    // Verifies resides in service package.
    @Test
    void residesInServicePackage() {
        assertEquals("com.fundoo.notes.service", UserRegistrationEventPublisher.class.getPackageName());
    }
}

