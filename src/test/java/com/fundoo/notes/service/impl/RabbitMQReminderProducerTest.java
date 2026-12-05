package com.fundoo.notes.service.impl;
import com.fundoo.notes.event.ReminderEvent;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
/*
 * Class Name  : RabbitMQReminderProducerTest
 * Description : Verifies reminder events are published to RabbitMQ.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
@ExtendWith(MockitoExtension.class)
class RabbitMQReminderProducerTest {
    @Mock private RabbitTemplate rabbitTemplate; // mock broker

    // Publishes event to configured exchange/routing key.
    @Test void shouldPublishEvent() {
        RabbitMQReminderProducer producer = new RabbitMQReminderProducer(rabbitTemplate, "ex", "rk");
        ReminderEvent event = new ReminderEvent(1L,2L,"u@e.com","t", LocalDateTime.now());
        producer.publish(event);
        verify(rabbitTemplate).convertAndSend("ex", "rk", event);
    }
    /* Uses provided exchange name. */
    @Test void shouldUseConfiguredExchange() {
        RabbitMQReminderProducer producer = new RabbitMQReminderProducer(rabbitTemplate, "my-ex", "rk");
        ReminderEvent event = new ReminderEvent(1L,2L,"u@e.com","t", LocalDateTime.now());
        producer.publish(event);
        verify(rabbitTemplate).convertAndSend(eq("my-ex"), eq("rk"), any(ReminderEvent.class));
    }
    // Uses provided routing key.
    @Test void shouldUseConfiguredRoutingKey() {
        RabbitMQReminderProducer producer = new RabbitMQReminderProducer(rabbitTemplate, "ex", "my-key");
        producer.publish(new ReminderEvent(1L,2L,"u@e.com","t", LocalDateTime.now()));
        verify(rabbitTemplate).convertAndSend(eq("ex"), eq("my-key"), any(ReminderEvent.class));
    }
    /* Can be constructed. */
    @Test void shouldCreateProducer() { assertNotNull(new RabbitMQReminderProducer(rabbitTemplate, "ex", "rk")); }
    // Publishes null-safe call (passes through).
    @Test void shouldPassEventObjectThrough() { RabbitMQReminderProducer producer=new RabbitMQReminderProducer(rabbitTemplate,"ex","rk"); ReminderEvent e=new ReminderEvent(null,null,null,null,null); producer.publish(e); verify(rabbitTemplate).convertAndSend("ex","rk",e); } // inline
}
