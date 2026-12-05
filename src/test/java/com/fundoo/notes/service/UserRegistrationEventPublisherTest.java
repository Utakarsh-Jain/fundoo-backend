package com.fundoo.notes.service;

import com.fundoo.notes.event.UserRegistrationEvent;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Modifier;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : UserRegistrationEventPublisherTest
 * Description : Verifies contract for publishing user registration events.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class UserRegistrationEventPublisherTest {
    // Confirms contract is an interface.
    @Test void shouldBeAnInterface() { assertTrue(UserRegistrationEventPublisher.class.isInterface()); }

    // Ensures publish method exists.
    @Test void shouldDeclarePublishMethod() throws Exception {
        var m = UserRegistrationEventPublisher.class.getMethod("publish", UserRegistrationEvent.class);
        assertEquals(void.class, m.getReturnType());
    }

    /* Verifies only one method is declared. */
    @Test void shouldDeclareExactlyOneMethod() {
        assertEquals(1, UserRegistrationEventPublisher.class.getDeclaredMethods().length);
    }

    // Confirms method is public abstract.
    @Test void shouldExposePublicAbstractMethod() throws Exception {
        var m = UserRegistrationEventPublisher.class.getMethod("publish", UserRegistrationEvent.class);
        assertTrue(Modifier.isPublic(m.getModifiers()));
        assertTrue(Modifier.isAbstract(m.getModifiers()));
    }

    /* Ensures parameter type is UserRegistrationEvent. */
    @Test void shouldAcceptUserRegistrationEventParameter() throws Exception {
        var m = UserRegistrationEventPublisher.class.getMethod("publish", UserRegistrationEvent.class);
        assertEquals(UserRegistrationEvent.class, m.getParameterTypes()[0]); // inline: event payload
    }
}