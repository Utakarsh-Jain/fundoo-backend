package com.fundoo.notes.service.impl;

/*
 * Class Name  : RabbitMQReminderConsumerTest
 * Description : Tests RabbitMQReminderConsumer behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fundoo.notes.event.ReminderEvent;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RabbitMQReminderConsumerTest {

    private final RabbitMQReminderConsumer consumer = new RabbitMQReminderConsumer();

    // Verifies consumes reminder event without error.
    @Test
    void consumesReminderEventWithoutError() {
        ReminderEvent event = new ReminderEvent(
                1L, 10L, "user@example.com", "Submit report", LocalDateTime.now().plusHours(1));
        assertDoesNotThrow(() -> consumer.consume(event));
    }

    // Verifies consumes event with null title without error.
    @Test
    void consumesEventWithNullTitleWithoutError() {
        ReminderEvent event = new ReminderEvent(
                2L, 20L, "user@example.com", null, LocalDateTime.now().plusHours(2));
        assertDoesNotThrow(() -> consumer.consume(event));
    }

    // Verifies throws null pointer exception when event is null.
    @Test
    void throwsNullPointerExceptionWhenEventIsNull() {
        assertThrows(NullPointerException.class, () -> consumer.consume(null));
    }

    // Verifies is annotated with component.
    @Test
    void isAnnotatedWithComponent() {
        assertTrue(RabbitMQReminderConsumer.class.isAnnotationPresent(Component.class));
    }

    // Verifies declares rabbit listener with configured queue.
    @Test
    void declaresRabbitListenerWithConfiguredQueue() throws NoSuchMethodException {
        Method method = RabbitMQReminderConsumer.class.getMethod("consume", ReminderEvent.class);
        RabbitListener listener = method.getAnnotation(RabbitListener.class);
        assertArrayEquals(new String[]{"${app.rabbitmq.reminder-queue}"}, listener.queues());
    }
}

