package com.fundoo.notes.service.impl;

import com.fundoo.notes.event.ReminderEvent;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import java.time.LocalDateTime;
import static org.mockito.Mockito.*;

/*
 * Class Name  : RabbitMQReminderProducerTest
 * Description : Verifies reminder events are published to RabbitMQ exchange.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class RabbitMQReminderProducerTest {
    // Ensures publish sends event to configured exchange/routing key.
    @Test void shouldPublishEventToRabbitMq() {
        RabbitTemplate template = mock(RabbitTemplate.class);
        var producer = new RabbitMQReminderProducer(template, "ex", "rk");
        ReminderEvent event = new ReminderEvent(1L,2L,"a@b.com","T", LocalDateTime.now());
        producer.publish(event);
        verify(template).convertAndSend("ex", "rk", event);
    }

    /* Verifies routing key is used. */
    @Test void shouldUseConfiguredRoutingKey() {
        RabbitTemplate template = mock(RabbitTemplate.class);
        var producer = new RabbitMQReminderProducer(template, "ex", "reminder.key");
        ReminderEvent event = new ReminderEvent(1L,2L,"a@b.com","T", LocalDateTime.now());
        producer.publish(event);
        verify(template).convertAndSend(eq("ex"), eq("reminder.key"), any(ReminderEvent.class));
    }

    // Verifies exchange is used.
    @Test void shouldUseConfiguredExchange() {
        RabbitTemplate template = mock(RabbitTemplate.class);
        var producer = new RabbitMQReminderProducer(template, "reminder.exchange", "rk");
        producer.publish(new ReminderEvent(1L,2L,"a@b.com","T", LocalDateTime.now()));
        verify(template).convertAndSend(eq("reminder.exchange"), eq("rk"), any(ReminderEvent.class));
    }

    /* Ensures publish is called once per event. */
    @Test void shouldPublishOncePerCall() {
        RabbitTemplate template = mock(RabbitTemplate.class);
        var producer = new RabbitMQReminderProducer(template, "ex", "rk");
        producer.publish(new ReminderEvent(1L,2L,"a@b.com","T", LocalDateTime.now()));
        verify(template, times(1)).convertAndSend(anyString(), anyString(), any(ReminderEvent.class));
    }

    // Ensures different events are forwarded.
    @Test void shouldPublishDifferentEvents() {
        RabbitTemplate template = mock(RabbitTemplate.class);
        var producer = new RabbitMQReminderProducer(template, "ex", "rk");
        ReminderEvent e2 = new ReminderEvent(3L,4L,"b@b.com","T2", LocalDateTime.now());
        producer.publish(e2);
        verify(template).convertAndSend("ex", "rk", e2); // inline: second event
    }
}