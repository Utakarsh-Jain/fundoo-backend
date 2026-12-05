package com.fundoo.notes.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fundoo.notes.event.UserRegistrationEvent;
import org.junit.jupiter.api.Test;
import org.springframework.jms.core.JmsTemplate;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/*
 * Class Name  : JmsUserRegistrationEventPublisherTest
 * Description : Verifies JMS publisher serializes and sends registration events.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class JmsUserRegistrationEventPublisherTest {
    // Ensures publish sends serialized message to queue.
    @Test void shouldPublishSerializedEvent() throws Exception {
        JmsTemplate jms = mock(JmsTemplate.class);
        ObjectMapper mapper = new ObjectMapper();
        var publisher = new JmsUserRegistrationEventPublisher(jms, mapper, "reg.queue");
        UserRegistrationEvent event = new UserRegistrationEvent(1L,"a@b.com","A");
        publisher.publish(event);
        verify(jms).convertAndSend(eq("reg.queue"), contains("a@b.com"));
    }

    /* Verifies queue name is used. */
    @Test void shouldUseConfiguredQueue() throws Exception {
        JmsTemplate jms = mock(JmsTemplate.class);
        var publisher = new JmsUserRegistrationEventPublisher(jms, new ObjectMapper(), "user.q");
        publisher.publish(new UserRegistrationEvent(2L,"b@b.com","B"));
        verify(jms).convertAndSend(eq("user.q"), anyString());
    }

    // Throws when serialization fails.
    @Test void shouldThrowWhenSerializationFails() throws Exception {
        JmsTemplate jms = mock(JmsTemplate.class);
        ObjectMapper mapper = mock(ObjectMapper.class);
        when(mapper.writeValueAsString(any())).thenThrow(new com.fasterxml.jackson.core.JsonProcessingException("fail") {});
        var publisher = new JmsUserRegistrationEventPublisher(jms, mapper, "q");
        assertThrows(IllegalStateException.class, () -> publisher.publish(new UserRegistrationEvent(1L,"a@b.com","A")));
    }

    /* Sends once per publish call. */
    @Test void shouldSendOnce() {
        JmsTemplate jms = mock(JmsTemplate.class);
        var publisher = new JmsUserRegistrationEventPublisher(jms, new ObjectMapper(), "q");
        publisher.publish(new UserRegistrationEvent(1L,"a@b.com","A"));
        verify(jms, times(1)).convertAndSend(anyString(), anyString()); // inline: single send
    }

    // Includes user id in payload.
    @Test void shouldIncludeUserIdInPayload() {
        JmsTemplate jms = mock(JmsTemplate.class);
        var publisher = new JmsUserRegistrationEventPublisher(jms, new ObjectMapper(), "q");
        publisher.publish(new UserRegistrationEvent(99L,"a@b.com","A"));
        verify(jms).convertAndSend(eq("q"), contains("99"));
    }
}