package com.fundoo.notes.config;

import org.junit.jupiter.api.Test;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : RabbitMQConfigTest
 * Description : Verifies RabbitMQ beans are created with configured names.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class RabbitMQConfigTest {

    // Helper builds a config with test property values injected.
    private RabbitMQConfig config() {
        RabbitMQConfig config = new RabbitMQConfig();
        ReflectionTestUtils.setField(config, "reminderQueue", "reminder.queue");
        ReflectionTestUtils.setField(config, "reminderExchange", "reminder.exchange");
        ReflectionTestUtils.setField(config, "reminderRoutingKey", "reminder.key");
        return config;
    }

    // Ensures reminder queue is durable and uses configured name.
    @Test
    void shouldCreateDurableReminderQueue() {
        Queue queue = config().reminderQueue();
        assertEquals("reminder.queue", queue.getName());
        assertTrue(queue.isDurable());
    }

    /* Verifies the direct exchange uses the configured name. */
    @Test
    void shouldCreateReminderExchange() {
        DirectExchange exchange = config().reminderExchange();
        assertEquals("reminder.exchange", exchange.getName());
    }

    // Confirms binding connects queue to exchange with routing key.
    @Test
    void shouldCreateReminderBinding() {
        RabbitMQConfig cfg = config();
        var binding = cfg.reminderBinding();
        assertEquals("reminder.queue", binding.getDestination());
        assertEquals("reminder.exchange", binding.getExchange()); // inline: exchange name
    }

    // Ensures JSON message converter bean is created.
    @Test
    void shouldCreateJacksonJsonMessageConverter() {
        assertInstanceOf(JacksonJsonMessageConverter.class, config().jacksonJsonMessageConverter());
    }

    /* Verifies binding uses the configured routing key. */
    @Test
    void shouldUseConfiguredRoutingKey() {
        RabbitMQConfig cfg = config();
        assertEquals("reminder.key", cfg.reminderBinding().getRoutingKey());
    }
}