package com.fundoo.notes.dto.request;

/*
 * Class Name  : LabelRequestDtoTest
 * Description : Tests LabelRequestDto behavior and contracts.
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

class LabelRequestDtoTest {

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

    // Verifies accepts valid label name.
    @Test
    void acceptsValidLabelName() {
        LabelRequestDto dto = new LabelRequestDto();
        dto.setName("Work");

        assertEquals("Work", dto.getName());
        assertTrue(validator.validate(dto).isEmpty());
    }

    // Verifies rejects blank or overlong label name.
    @Test
    void rejectsBlankOrOverlongLabelName() {
        LabelRequestDto blank = new LabelRequestDto();
        blank.setName(" ");
        assertFalse(validator.validate(blank).isEmpty());

        LabelRequestDto tooLong = new LabelRequestDto();
        tooLong.setName("a".repeat(51));
        assertFalse(validator.validate(tooLong).isEmpty());
    }

    // Verifies accepts label name at exact max length.
    @Test
    void acceptsLabelNameAtExactMaxLength() {
        LabelRequestDto dto = new LabelRequestDto();
        dto.setName("a".repeat(50));
        assertTrue(validator.validate(dto).isEmpty());
    }

    // Verifies rejects null label name.
    @Test
    void rejectsNullLabelName() {
        LabelRequestDto dto = new LabelRequestDto();
        dto.setName(null);
        assertFalse(validator.validate(dto).isEmpty());
    }

    // Verifies rejects empty label name.
    @Test
    void rejectsEmptyLabelName() {
        LabelRequestDto dto = new LabelRequestDto();
        dto.setName("");
        assertFalse(validator.validate(dto).isEmpty());
    }
}

