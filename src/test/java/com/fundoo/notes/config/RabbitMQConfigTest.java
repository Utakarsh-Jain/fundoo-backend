package com.fundoo.notes.config;

/*
 * Class Name  : RabbitMQConfigTest
 * Description : Tests RabbitMQConfig behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Configuration;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

class RabbitMQConfigTest {

    private RabbitMQConfig config;

    @BeforeEach
    void setUp() {
        config = new RabbitMQConfig();
        ReflectionTestUtils.setField(config, "reminderQueue", "fundoo.reminder.queue");
        ReflectionTestUtils.setField(config, "reminderExchange", "fundoo.reminder.exchange");
        ReflectionTestUtils.setField(config, "reminderRoutingKey", "reminder.created");
    }

    // Verifies creates queue exchange and binding.
    @Test
    void createsQueueExchangeAndBinding() {
        Queue queue = config.reminderQueue();
        DirectExchange exchange = config.reminderExchange();
        Binding binding = config.reminderBinding();

        assertEquals("fundoo.reminder.queue", queue.getName());
        assertTrue(queue.isDurable());
        assertEquals("fundoo.reminder.exchange", exchange.getName());
        assertEquals("fundoo.reminder.queue", binding.getDestination());
        assertEquals("fundoo.reminder.exchange", binding.getExchange());
        assertEquals("reminder.created", binding.getRoutingKey());
    }

    // Verifies creates message converter template and listener factory.
    @Test
    void createsMessageConverterTemplateAndListenerFactory() {
        ConnectionFactory connectionFactory = mock(ConnectionFactory.class);
        MessageConverter converter = config.jacksonJsonMessageConverter();

        assertInstanceOf(JacksonJsonMessageConverter.class, converter);

        RabbitTemplate template = config.rabbitTemplate(connectionFactory, converter);
        assertEquals(converter, template.getMessageConverter());

        SimpleRabbitListenerContainerFactory factory =
                config.rabbitListenerContainerFactory(connectionFactory, converter);
        assertNotNull(factory);
    }

    // Verifies creates durable reminder queue.
    @Test
    void createsDurableReminderQueue() {
        Queue queue = config.reminderQueue();
        assertEquals("fundoo.reminder.queue", queue.getName());
        assertTrue(queue.isDurable());
    }

    // Verifies creates direct exchange for reminders.
    @Test
    void createsDirectExchangeForReminders() {
        DirectExchange exchange = config.reminderExchange();
        assertEquals("fundoo.reminder.exchange", exchange.getName());
        assertTrue(exchange.isDurable());
    }

    // Verifies has configuration and enable rabbit annotations.
    @Test
    void hasConfigurationAndEnableRabbitAnnotations() {
        assertTrue(RabbitMQConfig.class.isAnnotationPresent(Configuration.class));
        assertTrue(RabbitMQConfig.class.isAnnotationPresent(EnableRabbit.class));
    }
}

