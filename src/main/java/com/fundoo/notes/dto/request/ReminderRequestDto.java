
package com.fundoo.notes.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Future;
import java.time.LocalDateTime;

/*
 * Class Name  : ReminderRequestDto
 * Description : Validates reminder scheduling requests.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */

public class ReminderRequestDto {

    @NotNull(message = "Note ID is required")
    private Long noteId;

    @NotNull(message = "Reminder time is required")
    @Future(message = "Reminder time must be in the future")
    private LocalDateTime reminderTime;

    // Handles get note id.
    public Long getNoteId() {
        return noteId;
    }

    // Handles set note id.
    public void setNoteId(Long noteId) {
        this.noteId = noteId;
    }

    // Handles get reminder time.
    public LocalDateTime getReminderTime() {
        return reminderTime;
    }

    // Handles set reminder time.
    public void setReminderTime(LocalDateTime reminderTime) {
        this.reminderTime = reminderTime;
    }
}

