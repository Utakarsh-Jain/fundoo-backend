package com.fundoo.notes.service.impl;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fundoo.notes.event.UserRegistrationEvent;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jms.core.JmsTemplate;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
/*
 * Class Name  : JmsUserRegistrationEventPublisherTest
 * Description : Verifies JMS publisher serializes and sends registration events.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
@ExtendWith(MockitoExtension.class)
class JmsUserRegistrationEventPublisherTest {
    @Mock private JmsTemplate jmsTemplate; // mock JMS

    // Publishes serialized event.
    @Test void shouldPublishSerializedEvent() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        JmsUserRegistrationEventPublisher publisher = new JmsUserRegistrationEventPublisher(jmsTemplate, mapper, "user.queue");
        UserRegistrationEvent event = new UserRegistrationEvent(1L,"U","u@e.com");
        publisher.publish(event);
        verify(jmsTemplate).convertAndSend(eq("user.queue"), eq(mapper.writeValueAsString(event)));
    }
    /* Throws when serialization fails. */
    @Test void shouldThrowWhenSerializationFails() throws Exception {
        ObjectMapper mapper = mock(ObjectMapper.class);
        when(mapper.writeValueAsString(any())).thenThrow(new com.fasterxml.jackson.core.JsonProcessingException("boom") {});
        JmsUserRegistrationEventPublisher publisher = new JmsUserRegistrationEventPublisher(jmsTemplate, mapper, "user.queue");
        assertThrows(IllegalStateException.class, () -> publisher.publish(new UserRegistrationEvent(1L,"U","u@e.com")));
    }
    // Can be constructed.
    @Test void shouldCreatePublisher() { assertNotNull(new JmsUserRegistrationEventPublisher(jmsTemplate, new ObjectMapper(), "q")); }
    /* Uses configured queue name. */
    @Test void shouldUseConfiguredQueue() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        JmsUserRegistrationEventPublisher publisher = new JmsUserRegistrationEventPublisher(jmsTemplate, mapper, "my.queue");
        publisher.publish(new UserRegistrationEvent(2L,"A","a@b.com"));
        verify(jmsTemplate).convertAndSend(eq("my.queue"), anyString());
    }
    // Sends JSON containing email.
    @Test void shouldSendJsonContainingEmail() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        JmsUserRegistrationEventPublisher publisher = new JmsUserRegistrationEventPublisher(jmsTemplate, mapper, "q");
        publisher.publish(new UserRegistrationEvent(3L,"N","n@e.com"));
        verify(jmsTemplate).convertAndSend(eq("q"), contains("n@e.com")); // inline: payload
    }
}
