package com.fundoo.notes.dto.request;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : NoteRequestDtoTest
 * Description : Validates NoteRequestDto constraints and accessors.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class NoteRequestDtoTest {
    private static Validator validator;
    @BeforeAll static void setup() { validator = Validation.buildDefaultValidatorFactory().getValidator(); }

    // Accepts a valid note request.
    @Test void shouldAcceptValidNoteRequest() {
        NoteRequestDto dto = new NoteRequestDto("Title", "Desc");
        assertTrue(validator.validate(dto).isEmpty());
    }

    /* Rejects blank title. */
    @Test void shouldRejectBlankTitle() {
        NoteRequestDto dto = new NoteRequestDto(" ", "Desc");
        assertFalse(validator.validate(dto).isEmpty());
    }

    // Allows null description.
    @Test void shouldAllowNullDescription() {
        NoteRequestDto dto = new NoteRequestDto("Title", null); // inline: optional description
        assertTrue(validator.validate(dto).isEmpty());
    }

    /* Verifies setters update fields. */
    @Test void shouldUpdateFieldsUsingSetters() {
        NoteRequestDto dto = new NoteRequestDto();
        dto.setTitle("T");
        dto.setDescription("D");
        assertEquals("T", dto.getTitle());
        assertEquals("D", dto.getDescription());
    }

    // Rejects null title.
    @Test void shouldRejectNullTitle() {
        NoteRequestDto dto = new NoteRequestDto();
        dto.setDescription("D");
        assertFalse(validator.validate(dto).isEmpty());
    }
}