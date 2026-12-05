package com.fundoo.notes.dto.request;
import jakarta.validation.Validation; import jakarta.validation.Validator; import org.junit.jupiter.api.BeforeAll; import org.junit.jupiter.api.Test; import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : LabelRequestDtoTest
 * Description : Verifies LabelRequestDto validation and accessors.
 * Author      : Utakarsh Jain
 * Date        : 25/11/2026
 */
class LabelRequestDtoTest {
    private static Validator validator;
    @BeforeAll static void setup(){ validator = Validation.buildDefaultValidatorFactory().getValidator(); }
    // Accepts valid name.
    @Test void shouldAcceptValidName(){ LabelRequestDto dto=new LabelRequestDto(); dto.setName("work"); assertTrue(validator.validate(dto).isEmpty()); }
    /* Rejects blank name. */
    @Test void shouldRejectBlankName(){ LabelRequestDto dto=new LabelRequestDto(); dto.setName(" "); assertFalse(validator.validate(dto).isEmpty()); }
    // Rejects too-long name.
    @Test void shouldRejectTooLongName(){ LabelRequestDto dto=new LabelRequestDto(); dto.setName("a".repeat(51)); assertFalse(validator.validate(dto).isEmpty()); }
    /* Getter returns name. */
    @Test void shouldReturnName(){ LabelRequestDto dto=new LabelRequestDto(); dto.setName("home"); assertEquals("home", dto.getName()); }
    // Rejects null name.
    @Test void shouldRejectNullName(){ LabelRequestDto dto=new LabelRequestDto(); assertFalse(validator.validate(dto).isEmpty()); } // inline
}