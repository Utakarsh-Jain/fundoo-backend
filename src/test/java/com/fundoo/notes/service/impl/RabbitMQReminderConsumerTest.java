package com.fundoo.notes.service.impl;
import com.fundoo.notes.event.ReminderEvent;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : RabbitMQReminderConsumerTest
 * Description : Verifies RabbitMQ reminder consumer handles events.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class RabbitMQReminderConsumerTest {
    // Consumes event without throwing.
    @Test void shouldConsumeEvent() { RabbitMQReminderConsumer consumer=new RabbitMQReminderConsumer(); assertDoesNotThrow(() -> consumer.consume(new ReminderEvent(1L,2L,"u@e.com","Title", LocalDateTime.now()))); }
    /* Handles event with different data. */
    @Test void shouldConsumeAnotherEvent() { RabbitMQReminderConsumer consumer=new RabbitMQReminderConsumer(); assertDoesNotThrow(() -> consumer.consume(new ReminderEvent(9L,8L,"x@y.com","Other", LocalDateTime.now().plusDays(1)))); }
    // Can be instantiated.
    @Test void shouldCreateConsumer() { assertNotNull(new RabbitMQReminderConsumer()); }
    /* Class is in impl package. */
    @Test void shouldBeInImplPackage() { assertEquals("com.fundoo.notes.service.impl", RabbitMQReminderConsumer.class.getPackageName()); }
    // Declares consume method.
    @Test void shouldDeclareConsumeMethod() throws Exception { assertNotNull(RabbitMQReminderConsumer.class.getDeclaredMethod("consume", ReminderEvent.class)); } // inline
}
