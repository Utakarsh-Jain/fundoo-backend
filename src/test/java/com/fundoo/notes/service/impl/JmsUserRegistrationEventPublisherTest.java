package com.fundoo.notes.service.impl;

/*
 * Class Name  : JmsUserRegistrationEventPublisherTest
 * Description : Tests JmsUserRegistrationEventPublisher behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fundoo.notes.event.UserRegistrationEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jms.core.JmsTemplate;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class JmsUserRegistrationEventPublisherTest {

    @Mock
    private JmsTemplate jmsTemplate;

    private JmsUserRegistrationEventPublisher publisher;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        objectMapper = new ObjectMapper();
        publisher = new JmsUserRegistrationEventPublisher(
                jmsTemplate,
                objectMapper,
                "user.registration.queue"
        );
    }

    // Verifies publishes serialized registration event.
    @Test
    void publishesSerializedRegistrationEvent() throws Exception {
        UserRegistrationEvent event = new UserRegistrationEvent(1L, "Utkarsh", "user@example.com");
        String expectedJson = objectMapper.writeValueAsString(event);

        publisher.publish(event);

        verify(jmsTemplate).convertAndSend("user.registration.queue", expectedJson);
    }

    // Verifies throws illegal state exception when serialization fails.
    @Test
    void throwsIllegalStateExceptionWhenSerializationFails() throws Exception {
        ObjectMapper failingMapper = mock(ObjectMapper.class);
        JmsUserRegistrationEventPublisher failingPublisher =
                new JmsUserRegistrationEventPublisher(jmsTemplate, failingMapper, "user.registration.queue");
        UserRegistrationEvent event = new UserRegistrationEvent(1L, "Utkarsh", "user@example.com");

        when(failingMapper.writeValueAsString(event))
                .thenThrow(new JsonProcessingException("boom") {});

        assertThrows(IllegalStateException.class, () -> failingPublisher.publish(event));
        verifyNoInteractions(jmsTemplate);
    }

    // Verifies includes all event fields in serialized json.
    @Test
    void includesAllEventFieldsInSerializedJson() {
        UserRegistrationEvent event = new UserRegistrationEvent(9L, "Alex", "alex@example.com");

        publisher.publish(event);

        ArgumentCaptor<String> captor = ArgumentCaptor.forClass(String.class);
        verify(jmsTemplate).convertAndSend(eq("user.registration.queue"), captor.capture());
        String json = captor.getValue();
        assertTrue(json.contains("\"userId\":9"));
        assertTrue(json.contains("\"firstName\":\"Alex\""));
        assertTrue(json.contains("\"email\":\"alex@example.com\""));
    }

    // Verifies publishes to configured queue name.
    @Test
    void publishesToConfiguredQueueName() {
        JmsUserRegistrationEventPublisher customPublisher =
                new JmsUserRegistrationEventPublisher(jmsTemplate, objectMapper, "custom.queue");
        UserRegistrationEvent event = new UserRegistrationEvent(2L, "Sam", "sam@example.com");

        customPublisher.publish(event);

        verify(jmsTemplate).convertAndSend(eq("custom.queue"), org.mockito.ArgumentMatchers.anyString());
    }

    // Verifies propagates jms template exception.
    @Test
    void propagatesJmsTemplateException() {
        UserRegistrationEvent event = new UserRegistrationEvent(3L, "Sam", "sam@example.com");
        doThrow(new RuntimeException("Broker down"))
                .when(jmsTemplate).convertAndSend(eq("user.registration.queue"), org.mockito.ArgumentMatchers.anyString());

        assertThrows(RuntimeException.class, () -> publisher.publish(event));
    }
}

