package com.fundoo.notes.dto.request;
import jakarta.validation.Validation; import jakarta.validation.Validator; import org.junit.jupiter.api.BeforeAll; import org.junit.jupiter.api.Test; import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : VerifyEmailRequestDtoTest
 * Description : Verifies VerifyEmailRequestDto validation and accessors.
 * Author      : Utakarsh Jain
 * Date        : 26/11/2026
 */
class VerifyEmailRequestDtoTest {
    private static Validator validator;
    @BeforeAll static void setup(){ validator = Validation.buildDefaultValidatorFactory().getValidator(); }
    // Accepts valid token.
    @Test void shouldAcceptValidToken(){ VerifyEmailRequestDto dto=new VerifyEmailRequestDto(); dto.setToken("tok"); assertTrue(validator.validate(dto).isEmpty()); }
    /* Rejects blank token. */
    @Test void shouldRejectBlankToken(){ VerifyEmailRequestDto dto=new VerifyEmailRequestDto(); dto.setToken(" "); assertFalse(validator.validate(dto).isEmpty()); }
    // Rejects null token.
    @Test void shouldRejectNullToken(){ VerifyEmailRequestDto dto=new VerifyEmailRequestDto(); assertFalse(validator.validate(dto).isEmpty()); }
    /* Getter returns token. */
    @Test void shouldReturnToken(){ VerifyEmailRequestDto dto=new VerifyEmailRequestDto(); dto.setToken("abc"); assertEquals("abc", dto.getToken()); }
    // Setter updates token.
    @Test void shouldUpdateToken(){ VerifyEmailRequestDto dto=new VerifyEmailRequestDto(); dto.setToken("one"); dto.setToken("two"); assertEquals("two", dto.getToken()); } // inline
}