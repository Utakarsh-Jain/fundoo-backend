package com.fundoo.notes.dto.request;
import jakarta.validation.Validation; import jakarta.validation.Validator; import org.junit.jupiter.api.BeforeAll; import org.junit.jupiter.api.Test; import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : EmailRequestDtoTest
 * Description : Verifies EmailRequestDto validation and accessors.
 * Author      : Utakarsh Jain
 * Date        : 26/11/2026
 */
class EmailRequestDtoTest {
    private static Validator validator;
    @BeforeAll static void setup(){ validator = Validation.buildDefaultValidatorFactory().getValidator(); }
    // Accepts valid email.
    @Test void shouldAcceptValidEmail(){ EmailRequestDto dto=new EmailRequestDto(); dto.setEmail("u@e.com"); assertTrue(validator.validate(dto).isEmpty()); }
    /* Rejects invalid email. */
    @Test void shouldRejectInvalidEmail(){ EmailRequestDto dto=new EmailRequestDto(); dto.setEmail("bad"); assertFalse(validator.validate(dto).isEmpty()); }
    // Rejects blank email.
    @Test void shouldRejectBlankEmail(){ EmailRequestDto dto=new EmailRequestDto(); dto.setEmail(" "); assertFalse(validator.validate(dto).isEmpty()); }
    /* Getter returns email. */
    @Test void shouldReturnEmail(){ EmailRequestDto dto=new EmailRequestDto(); dto.setEmail("x@y.com"); assertEquals("x@y.com", dto.getEmail()); }
    // Rejects null email.
    @Test void shouldRejectNullEmail(){ EmailRequestDto dto=new EmailRequestDto(); assertFalse(validator.validate(dto).isEmpty()); } // inline
}