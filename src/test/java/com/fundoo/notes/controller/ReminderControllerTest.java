package com.fundoo.notes.controller;

/*
 * Class Name  : ReminderControllerTest
 * Description : Tests ReminderController behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fundoo.notes.dto.request.ReminderRequestDto;
import com.fundoo.notes.dto.request.ReminderUpdateRequestDto;
import com.fundoo.notes.dto.response.ReminderResponseDto;
import com.fundoo.notes.service.ReminderService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReminderControllerTest {

    @Mock
    private ReminderService reminderService;

    @InjectMocks
    private ReminderController reminderController;

    private LocalDateTime reminderTime;
    private ReminderResponseDto response;

    @BeforeEach
    void setUp() {
        reminderTime = LocalDateTime.now().plusDays(2).withNano(0);
        response = new ReminderResponseDto(100L, 20L, "Project", reminderTime);
    }

    // Verifies create reminder delegates to service and returns created.
    @Test
    void createReminderDelegatesToServiceAndReturnsCreated() {
        ReminderRequestDto request = new ReminderRequestDto();
        request.setNoteId(20L);
        request.setReminderTime(reminderTime);
        when(reminderService.createReminder("Bearer token", request))
                .thenReturn(response);

        ResponseEntity<ReminderResponseDto> result =
                reminderController.createReminder(request, "Bearer token");

        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        assertEquals(100L, result.getBody().getId());
    }

    // Verifies get all reminders delegates to service and returns ok.
    @Test
    void getAllRemindersDelegatesToServiceAndReturnsOk() {
        when(reminderService.getAllReminders("Bearer token"))
                .thenReturn(List.of(response));

        ResponseEntity<List<ReminderResponseDto>> result =
                reminderController.getAllReminders("Bearer token");

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(1, result.getBody().size());
    }

    // Verifies update reminder delegates to service and returns ok.
    @Test
    void updateReminderDelegatesToServiceAndReturnsOk() {
        ReminderUpdateRequestDto request = new ReminderUpdateRequestDto();
        request.setReminderTime(reminderTime);
        when(reminderService.updateReminder(100L, "Bearer token", request))
                .thenReturn(response);

        ResponseEntity<ReminderResponseDto> result =
                reminderController.updateReminder(100L, request, "Bearer token");

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(100L, result.getBody().getId());
    }

    // Verifies delete reminder delegates to service and returns no content.
    @Test
    void deleteReminderDelegatesToServiceAndReturnsNoContent() {
        ResponseEntity<Void> result =
                reminderController.deleteReminder(100L, "Bearer token");

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
        verify(reminderService).deleteReminder(100L, "Bearer token");
    }

    // Verifies get all reminders returns empty list when no reminders exist.
    @Test
    void getAllRemindersReturnsEmptyListWhenNoRemindersExist() {
        when(reminderService.getAllReminders("Bearer token")).thenReturn(List.of());

        ResponseEntity<List<ReminderResponseDto>> result =
                reminderController.getAllReminders("Bearer token");

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(0, result.getBody().size());
    }
}

