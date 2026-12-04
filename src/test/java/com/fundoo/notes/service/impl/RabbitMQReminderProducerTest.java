package com.fundoo.notes.service.impl;

/*
 * Class Name  : RabbitMQReminderProducerTest
 * Description : Tests RabbitMQReminderProducer behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fundoo.notes.event.ReminderEvent;
import com.fundoo.notes.service.ReminderEventPublisher;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class RabbitMQReminderProducerTest {

    @Mock
    private RabbitTemplate rabbitTemplate;

    private RabbitMQReminderProducer producer;

    @BeforeEach
    void setUp() {
        producer = new RabbitMQReminderProducer(
                rabbitTemplate,
                "fundoo.reminder.exchange",
                "reminder.created"
        );
    }

    // Verifies publishes reminder event to configured exchange and routing key.
    @Test
    void publishesReminderEventToConfiguredExchangeAndRoutingKey() {
        ReminderEvent event = new ReminderEvent(
                1L, 2L, "user@example.com", "Meeting", LocalDateTime.now().plusDays(1));
        producer.publish(event);
        verify(rabbitTemplate).convertAndSend("fundoo.reminder.exchange", "reminder.created", event);
    }

    // Verifies implements reminder event publisher interface.
    @Test
    void implementsReminderEventPublisherInterface() {
        assertInstanceOf(ReminderEventPublisher.class, producer);
    }

    // Verifies is annotated with service.
    @Test
    void isAnnotatedWithService() {
        assertTrue(RabbitMQReminderProducer.class.isAnnotationPresent(Service.class));
    }

    // Verifies publishes multiple events sequentially.
    @Test
    void publishesMultipleEventsSequentially() {
        ReminderEvent first = new ReminderEvent(1L, 2L, "a@example.com", "First", LocalDateTime.now().plusHours(1));
        ReminderEvent second = new ReminderEvent(1L, 3L, "a@example.com", "Second", LocalDateTime.now().plusHours(2));

        producer.publish(first);
        producer.publish(second);

        verify(rabbitTemplate, times(1)).convertAndSend("fundoo.reminder.exchange", "reminder.created", first);
        verify(rabbitTemplate, times(1)).convertAndSend("fundoo.reminder.exchange", "reminder.created", second);
    }

    // Verifies propagates rabbit template exception.
    @Test
    void propagatesRabbitTemplateException() {
        ReminderEvent event = new ReminderEvent(1L, 2L, "a@example.com", "Fail", LocalDateTime.now().plusHours(1));
        doThrow(new RuntimeException("RabbitMQ down"))
                .when(rabbitTemplate).convertAndSend("fundoo.reminder.exchange", "reminder.created", event);

        assertThrows(RuntimeException.class, () -> producer.publish(event));
    }
}

