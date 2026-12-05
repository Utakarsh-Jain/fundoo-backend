package com.fundoo.notes.controller;

import com.fundoo.notes.dto.request.ReminderRequestDto;
import com.fundoo.notes.entity.Note;
import com.fundoo.notes.entity.User;
import com.fundoo.notes.repository.NoteRepository;
import com.fundoo.notes.repository.UserRepository;
import com.fundoo.notes.service.ReminderEventPublisher;
import com.fundoo.notes.service.TokenService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import java.time.LocalDateTime;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/*
 * Class Name  : ReminderControllerTest
 * Description : Verifies reminder creation publishes events for valid requests.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
@ExtendWith(MockitoExtension.class)
class ReminderControllerTest {
    @Mock private ReminderEventPublisher eventPublisher;
    @Mock private NoteRepository noteRepository;
    @Mock private UserRepository userRepository;
    @Mock private TokenService tokenService;
    @InjectMocks private ReminderController reminderController;

    // Publishes reminder event for valid owner and note.
    @Test void shouldPublishReminderEvent() {
        ReminderRequestDto req = new ReminderRequestDto();
        req.setNoteId(10L); req.setReminderTime(LocalDateTime.now().plusHours(1));
        User user = new User("U","u@e.com","p"); user.setId(1L);
        Note note = new Note("T","D",user); note.setId(10L);
        when(tokenService.extractSubject("tok")).thenReturn("u@e.com");
        when(userRepository.findByEmail("u@e.com")).thenReturn(Optional.of(user));
        when(noteRepository.findById(10L)).thenReturn(Optional.of(note));
        var resp = reminderController.createReminder(req, "Bearer tok");
        assertEquals(HttpStatus.ACCEPTED, resp.getStatusCode());
        verify(eventPublisher).publish(any());
    }

    /* Rejects invalid authorization header. */
    @Test void shouldRejectInvalidAuthorizationHeader() {
        ReminderRequestDto req = new ReminderRequestDto();
        req.setNoteId(1L); req.setReminderTime(LocalDateTime.now().plusHours(1));
        assertThrows(IllegalArgumentException.class, () -> reminderController.createReminder(req, "Bad token"));
    }

    // Rejects when user is not found.
    @Test void shouldRejectMissingUser() {
        ReminderRequestDto req = new ReminderRequestDto();
        req.setNoteId(1L); req.setReminderTime(LocalDateTime.now().plusHours(1));
        when(tokenService.extractSubject("tok")).thenReturn("u@e.com");
        when(userRepository.findByEmail("u@e.com")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> reminderController.createReminder(req, "Bearer tok"));
    }

    /* Rejects when note is not found. */
    @Test void shouldRejectMissingNote() {
        ReminderRequestDto req = new ReminderRequestDto();
        req.setNoteId(1L); req.setReminderTime(LocalDateTime.now().plusHours(1));
        User user = new User("U","u@e.com","p"); user.setId(1L);
        when(tokenService.extractSubject("tok")).thenReturn("u@e.com");
        when(userRepository.findByEmail("u@e.com")).thenReturn(Optional.of(user));
        when(noteRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> reminderController.createReminder(req, "Bearer tok"));
    }

    // Rejects when note belongs to another user.
    @Test void shouldRejectNoteOwnedByAnotherUser() {
        ReminderRequestDto req = new ReminderRequestDto();
        req.setNoteId(10L); req.setReminderTime(LocalDateTime.now().plusHours(1));
        User user = new User("U","u@e.com","p"); user.setId(1L);
        User other = new User("O","o@e.com","p"); other.setId(2L);
        Note note = new Note("T","D",other); note.setId(10L); // inline: different owner
        when(tokenService.extractSubject("tok")).thenReturn("u@e.com");
        when(userRepository.findByEmail("u@e.com")).thenReturn(Optional.of(user));
        when(noteRepository.findById(10L)).thenReturn(Optional.of(note));
        assertThrows(IllegalArgumentException.class, () -> reminderController.createReminder(req, "Bearer tok"));
    }
}