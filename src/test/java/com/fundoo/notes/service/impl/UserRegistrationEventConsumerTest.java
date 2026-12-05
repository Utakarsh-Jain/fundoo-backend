package com.fundoo.notes.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : UserRegistrationEventConsumerTest
 * Description : Verifies JMS registration consumer parses and handles messages.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class UserRegistrationEventConsumerTest {
    // Ensures valid JSON message is consumed.
    @Test void shouldConsumeValidMessage() {
        var consumer = new UserRegistrationEventConsumer(new ObjectMapper());
        String msg = "{\"userId\":1,\"email\":\"a@b.com\",\"firstName\":\"A\"}";
        assertDoesNotThrow(() -> consumer.consume(msg));
    }

    /* Throws on invalid JSON. */
    @Test void shouldThrowOnInvalidMessage() {
        var consumer = new UserRegistrationEventConsumer(new ObjectMapper());
        assertThrows(IllegalStateException.class, () -> consumer.consume("not-json"));
    }

    // Handles another valid payload.
    @Test void shouldConsumeAnotherValidMessage() {
        var consumer = new UserRegistrationEventConsumer(new ObjectMapper());
        String msg = "{\"userId\":2,\"email\":\"x@y.com\",\"firstName\":\"X\"}";
        assertDoesNotThrow(() -> consumer.consume(msg)); // inline: different payload
    }

    /* Ensures consumer can be constructed. */
    @Test void shouldCreateConsumer() {
        assertNotNull(new UserRegistrationEventConsumer(new ObjectMapper()));
    }

    // Throws on empty message.
    @Test void shouldThrowOnEmptyMessage() {
        var consumer = new UserRegistrationEventConsumer(new ObjectMapper());
        assertThrows(IllegalStateException.class, () -> consumer.consume(""));
    }
}