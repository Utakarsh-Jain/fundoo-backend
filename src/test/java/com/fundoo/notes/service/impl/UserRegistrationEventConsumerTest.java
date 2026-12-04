package com.fundoo.notes.service.impl;

/*
 * Class Name  : UserRegistrationEventConsumerTest
 * Description : Tests UserRegistrationEventConsumer behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fundoo.notes.event.UserRegistrationEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserRegistrationEventConsumerTest {

    private ObjectMapper objectMapper;
    private UserRegistrationEventConsumer consumer;

    @BeforeEach
    void setUp() {
        objectMapper = new ObjectMapper();
        consumer = new UserRegistrationEventConsumer(objectMapper);
    }

    // Verifies consumes valid registration event message.
    @Test
    void consumesValidRegistrationEventMessage() throws Exception {
        String payload = objectMapper.writeValueAsString(
                new UserRegistrationEvent(5L, "Utkarsh", "user@example.com")
        );

        assertDoesNotThrow(() -> consumer.consume(payload));
    }

    // Verifies throws illegal state exception on invalid json.
    @Test
    void throwsIllegalStateExceptionOnInvalidJson() {
        assertThrows(IllegalStateException.class, () -> consumer.consume("{invalid-json"));
    }

    // Verifies throws illegal state exception when message is null.
    @Test
    void throwsIllegalStateExceptionWhenMessageIsNull() {
        assertThrows(IllegalStateException.class, () -> consumer.consume(null));
    }

    // Verifies is annotated with component.
    @Test
    void isAnnotatedWithComponent() {
        assertTrue(UserRegistrationEventConsumer.class.isAnnotationPresent(Component.class));
    }

    // Verifies declares jms listener with configured destination.
    @Test
    void declaresJmsListenerWithConfiguredDestination() throws NoSuchMethodException {
        Method method = UserRegistrationEventConsumer.class.getMethod("consume", String.class);
        JmsListener listener = method.getAnnotation(JmsListener.class);
        assertEquals("${app.jms.user-registration-queue}", listener.destination());
    }
}

