package com.fundoo.notes.dto.request;

/*
 * Class Name  : NoteRequestDtoTest
 * Description : Tests NoteRequestDto behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NoteRequestDtoTest {

    private static ValidatorFactory factory;
    private static Validator validator;

    @BeforeAll
    static void setUp() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void tearDown() {
        factory.close();
    }

    // Verifies accepts valid note request.
    @Test
    void acceptsValidNoteRequest() {
        NoteRequestDto dto = new NoteRequestDto("Title", "Description");

        assertEquals("Title", dto.getTitle());
        assertEquals("Description", dto.getDescription());
        assertTrue(validator.validate(dto).isEmpty());
    }

    // Verifies rejects blank title.
    @Test
    void rejectsBlankTitle() {
        NoteRequestDto dto = new NoteRequestDto();
        dto.setTitle("   ");
        dto.setDescription("Optional");

        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies rejects null title.
    @Test
    void rejectsNullTitle() {
        NoteRequestDto dto = new NoteRequestDto();
        dto.setTitle(null);
        dto.setDescription("Body");
        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies allows null description when title is present.
    @Test
    void allowsNullDescriptionWhenTitleIsPresent() {
        NoteRequestDto dto = new NoteRequestDto();
        dto.setTitle("Valid Title");
        dto.setDescription(null);
        assertTrue(validator.validate(dto).isEmpty());
    }

    // Verifies allows empty description when title is present.
    @Test
    void allowsEmptyDescriptionWhenTitleIsPresent() {
        NoteRequestDto dto = new NoteRequestDto("Title", "");
        assertTrue(validator.validate(dto).isEmpty());
    }
}

