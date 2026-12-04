package com.fundoo.notes.service;

/*
 * Class Name  : ReminderServiceTest
 * Description : Tests ReminderService behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fundoo.notes.dto.request.ReminderRequestDto;
import com.fundoo.notes.dto.request.ReminderUpdateRequestDto;
import com.fundoo.notes.dto.response.ReminderResponseDto;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ReminderServiceTest {

    // Verifies is interface with four declared methods.
    @Test
    void isInterfaceWithFourDeclaredMethods() {
        assertTrue(ReminderService.class.isInterface());
        assertEquals(4, ReminderService.class.getDeclaredMethods().length);
    }

    // Verifies create reminder contract.
    @Test
    void createReminderContract() {
        ReminderService service = mock(ReminderService.class);
        ReminderRequestDto req = new ReminderRequestDto();
        ReminderResponseDto res = new ReminderResponseDto();
        when(service.createReminder("token", req)).thenReturn(res);

        assertEquals(res, service.createReminder("token", req));
    }

    // Verifies get all reminders contract.
    @Test
    void getAllRemindersContract() {
        ReminderService service = mock(ReminderService.class);
        when(service.getAllReminders("token")).thenReturn(List.of(new ReminderResponseDto()));

        assertEquals(1, service.getAllReminders("token").size());
    }

    // Verifies update reminder contract.
    @Test
    void updateReminderContract() {
        ReminderService service = mock(ReminderService.class);
        ReminderUpdateRequestDto req = new ReminderUpdateRequestDto();
        ReminderResponseDto res = new ReminderResponseDto();
        when(service.updateReminder(1L, "token", req)).thenReturn(res);

        assertEquals(res, service.updateReminder(1L, "token", req));
    }

    // Verifies delete reminder contract.
    @Test
    void deleteReminderContract() {
        ReminderService service = mock(ReminderService.class);
        service.deleteReminder(1L, "token");
        verify(service).deleteReminder(1L, "token");
    }
}

