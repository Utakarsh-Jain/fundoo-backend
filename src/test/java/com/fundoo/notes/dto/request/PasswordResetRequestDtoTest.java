package com.fundoo.notes.dto.request;
import jakarta.validation.Validation; import jakarta.validation.Validator; import org.junit.jupiter.api.BeforeAll; import org.junit.jupiter.api.Test; import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : PasswordResetRequestDtoTest
 * Description : Verifies PasswordResetRequestDto validation and accessors.
 * Author      : Utakarsh Jain
 * Date        : 26/11/2026
 */
class PasswordResetRequestDtoTest {
    private static Validator validator;
    @BeforeAll static void setup(){ validator = Validation.buildDefaultValidatorFactory().getValidator(); }
    // Accepts valid payload.
    @Test void shouldAcceptValidResetRequest(){ PasswordResetRequestDto dto=new PasswordResetRequestDto(); dto.setToken("tok"); dto.setNewPassword("123456"); assertTrue(validator.validate(dto).isEmpty()); }
    /* Rejects blank token. */
    @Test void shouldRejectBlankToken(){ PasswordResetRequestDto dto=new PasswordResetRequestDto(); dto.setToken(" "); dto.setNewPassword("123456"); assertFalse(validator.validate(dto).isEmpty()); }
    // Rejects short password.
    @Test void shouldRejectShortPassword(){ PasswordResetRequestDto dto=new PasswordResetRequestDto(); dto.setToken("tok"); dto.setNewPassword("123"); assertFalse(validator.validate(dto).isEmpty()); }
    /* Getters return values. */
    @Test void shouldReturnConfiguredValues(){ PasswordResetRequestDto dto=new PasswordResetRequestDto(); dto.setToken("tok"); dto.setNewPassword("123456"); assertEquals("tok", dto.getToken()); assertEquals("123456", dto.getNewPassword()); }
    // Rejects blank password.
    @Test void shouldRejectBlankPassword(){ PasswordResetRequestDto dto=new PasswordResetRequestDto(); dto.setToken("tok"); dto.setNewPassword(""); assertFalse(validator.validate(dto).isEmpty()); } // inline
}