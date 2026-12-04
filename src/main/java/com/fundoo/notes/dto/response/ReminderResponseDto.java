
package com.fundoo.notes.dto.response;

import java.time.LocalDateTime;

/*
 * Class Name  : ReminderResponseDto
 * Description : Returns reminder details to the client.
 * Author      : Utakarsh Jain
 * Date        : 26/11/2026
 */

public class ReminderResponseDto {

    private Long id;
    private Long noteId;
    private String noteTitle;
    private LocalDateTime reminderTime;

    // Initializes ReminderResponseDto dependencies.
    public ReminderResponseDto() {
    }

    // Initializes ReminderResponseDto dependencies.
    public ReminderResponseDto(
            Long id,
            Long noteId,
            String noteTitle,
            LocalDateTime reminderTime) {

        this.id = id;
        this.noteId = noteId;
        this.noteTitle = noteTitle;
        this.reminderTime = reminderTime;
    }

    // Handles get id.
    public Long getId() {
        return id;
    }

    // Handles set id.
    public void setId(Long id) {
        this.id = id;
    }

    // Handles get note id.
    public Long getNoteId() {
        return noteId;
    }

    // Handles set note id.
    public void setNoteId(Long noteId) {
        this.noteId = noteId;
    }

    // Handles get note title.
    public String getNoteTitle() {
        return noteTitle;
    }

    // Handles set note title.
    public void setNoteTitle(String noteTitle) {
        this.noteTitle = noteTitle;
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

