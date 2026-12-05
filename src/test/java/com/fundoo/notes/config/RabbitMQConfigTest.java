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
    // Builds config with injected test properties.
    private RabbitMQConfig config() {
        RabbitMQConfig c = new RabbitMQConfig();
        ReflectionTestUtils.setField(c, "reminderQueue", "reminder.queue");
        ReflectionTestUtils.setField(c, "reminderExchange", "reminder.exchange");
        ReflectionTestUtils.setField(c, "reminderRoutingKey", "reminder.key");
        return c;
    }
    // Queue should be durable and named.
    @Test void shouldCreateDurableReminderQueue() { Queue q=config().reminderQueue(); assertEquals("reminder.queue", q.getName()); assertTrue(q.isDurable()); }
    /* Exchange should use configured name. */
    @Test void shouldCreateReminderExchange() { DirectExchange ex=config().reminderExchange(); assertEquals("reminder.exchange", ex.getName()); }
    // Binding should connect queue and exchange.
    @Test void shouldCreateReminderBinding() { var b=config().reminderBinding(); assertEquals("reminder.queue", b.getDestination()); assertEquals("reminder.exchange", b.getExchange()); }
    /* Converter bean should be Jackson JSON converter. */
    @Test void shouldCreateJacksonJsonMessageConverter() { assertInstanceOf(JacksonJsonMessageConverter.class, config().jacksonJsonMessageConverter()); }
    // Binding should use routing key.
    @Test void shouldUseConfiguredRoutingKey() { assertEquals("reminder.key", config().reminderBinding().getRoutingKey()); } // inline: routing key
}