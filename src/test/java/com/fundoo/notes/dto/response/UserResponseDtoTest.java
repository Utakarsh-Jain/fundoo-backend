package com.fundoo.notes.dto.response;
import org.junit.jupiter.api.Test; import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : UserResponseDtoTest
 * Description : Verifies UserResponseDto constructors and accessors.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class UserResponseDtoTest {
    // Stores constructor values.
    @Test void shouldCreateDtoWithConstructor(){ UserResponseDto dto=new UserResponseDto(1L,"U","u@e.com"); assertEquals(1L,dto.getId()); assertEquals("U",dto.getFirstName()); }
    /* Setters update values. */
    @Test void shouldUpdateFieldsUsingSetters(){ UserResponseDto dto=new UserResponseDto(); dto.setId(2L); dto.setFirstName("X"); dto.setEmail("x@y.com"); assertEquals(2L,dto.getId()); assertEquals("x@y.com",dto.getEmail()); }
    // Default constructor empty.
    @Test void shouldCreateEmptyDto(){ UserResponseDto dto=new UserResponseDto(); assertNull(dto.getId()); assertNull(dto.getEmail()); }
    /* Allows null email. */
    @Test void shouldAllowNullEmail(){ UserResponseDto dto=new UserResponseDto(1L,"U",null); assertNull(dto.getEmail()); }
    // Stores first name.
    @Test void shouldStoreFirstName(){ UserResponseDto dto=new UserResponseDto(); dto.setFirstName("Test"); assertEquals("Test",dto.getFirstName()); } // inline
}