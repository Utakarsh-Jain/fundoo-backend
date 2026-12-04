
package com.fundoo.notes.dto.request;

import jakarta.validation.constraints.NotBlank;

/*
 * Class Name  : NoteRequestDto
 * Description : Accepts and validates note creation details
 *               received from the client.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */

public class NoteRequestDto {

    @NotBlank(message = "Note title is required")
    private String title;

    private String description;

    // Initializes NoteRequestDto dependencies.
    public NoteRequestDto() {
    }

    // Initializes NoteRequestDto dependencies.
    public NoteRequestDto(String title, String description) {
        this.title = title;
        this.description = description;
    }

    // Handles get title.
    public String getTitle() {
        return title;
    }

    // Handles set title.
    public void setTitle(String title) {
        this.title = title;
    }

    // Handles get description.
    public String getDescription() {
        return description;
    }

    // Handles set description.
    public void setDescription(String description) {
        this.description = description;
    }
}

