package com.fundoo.notes.service.impl;

import com.fundoo.notes.event.ReminderEvent;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : RabbitMQReminderConsumerTest
 * Description : Verifies RabbitMQ reminder consumer handles events safely.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class RabbitMQReminderConsumerTest {
    // Ensures consumer can be created.
    @Test void shouldCreateConsumer() {
        assertNotNull(new RabbitMQReminderConsumer());
    }

    /* Consumes a valid event without throwing. */
    @Test void shouldConsumeReminderEvent() {
        RabbitMQReminderConsumer consumer = new RabbitMQReminderConsumer();
        ReminderEvent event = new ReminderEvent(1L,2L,"a@b.com","Title", LocalDateTime.now());
        assertDoesNotThrow(() -> consumer.consume(event));
    }

    // Consumes another event payload.
    @Test void shouldConsumeDifferentEvent() {
        RabbitMQReminderConsumer consumer = new RabbitMQReminderConsumer();
        ReminderEvent event = new ReminderEvent(9L,8L,"x@y.com","Note", LocalDateTime.now().plusDays(1));
        assertDoesNotThrow(() -> consumer.consume(event));
    }

    /* Verifies class is in impl package. */
    @Test void shouldBeInImplPackage() {
        assertEquals("com.fundoo.notes.service.impl", RabbitMQReminderConsumer.class.getPackageName());
    }

    // Ensures consume method exists.
    @Test void shouldDeclareConsumeMethod() throws Exception {
        assertNotNull(RabbitMQReminderConsumer.class.getDeclaredMethod("consume", ReminderEvent.class)); // inline: listener method
    }
}