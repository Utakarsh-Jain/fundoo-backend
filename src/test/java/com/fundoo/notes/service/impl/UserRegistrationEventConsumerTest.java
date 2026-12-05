package com.fundoo.notes.service.impl;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : UserRegistrationEventConsumerTest
 * Description : Verifies JMS consumer parses and handles registration events.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class UserRegistrationEventConsumerTest {
    private final ObjectMapper mapper = new ObjectMapper(); // real mapper

    // Consumes valid message.
    @Test void shouldConsumeValidMessage() {
        UserRegistrationEventConsumer consumer = new UserRegistrationEventConsumer(mapper);
        assertDoesNotThrow(() -> consumer.consume("{\"userId\":1,\"firstName\":\"U\",\"email\":\"u@e.com\"}"));
    }
    /* Rejects invalid JSON. */
    @Test void shouldThrowForInvalidJson() {
        UserRegistrationEventConsumer consumer = new UserRegistrationEventConsumer(mapper);
        assertThrows(IllegalStateException.class, () -> consumer.consume("not-json"));
    }
    // Rejects empty message.
    @Test void shouldThrowForEmptyMessage() {
        UserRegistrationEventConsumer consumer = new UserRegistrationEventConsumer(mapper);
        assertThrows(IllegalStateException.class, () -> consumer.consume(""));
    }
    /* Can be constructed. */
    @Test void shouldCreateConsumer() { assertNotNull(new UserRegistrationEventConsumer(mapper)); }
    // Handles message with null fields.
    @Test void shouldConsumeMessageWithNullFields() {
        UserRegistrationEventConsumer consumer = new UserRegistrationEventConsumer(mapper);
        assertDoesNotThrow(() -> consumer.consume("{\"userId\":null,\"firstName\":null,\"email\":null}")); // inline
    }
}
