package com.fundoo.notes.dto.response;
import org.junit.jupiter.api.Test; import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : LoginResponseDtoTest
 * Description : Verifies LoginResponseDto constructors and accessors.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class LoginResponseDtoTest {
    // Stores constructor values.
    @Test void shouldCreateDtoWithConstructor(){ LoginResponseDto dto=new LoginResponseDto("token","ok"); assertEquals("token",dto.getToken()); assertEquals("ok",dto.getMessage()); }
    /* Setters update values. */
    @Test void shouldUpdateFieldsUsingSetters(){ LoginResponseDto dto=new LoginResponseDto(); dto.setToken("t2"); dto.setMessage("m2"); assertEquals("t2",dto.getToken()); assertEquals("m2",dto.getMessage()); }
    // Default constructor empty.
    @Test void shouldCreateEmptyDto(){ LoginResponseDto dto=new LoginResponseDto(); assertNull(dto.getToken()); assertNull(dto.getMessage()); }
    /* Allows null token. */
    @Test void shouldAllowNullToken(){ LoginResponseDto dto=new LoginResponseDto(null,"ok"); assertNull(dto.getToken()); }
    // Allows null message.
    @Test void shouldAllowNullMessage(){ LoginResponseDto dto=new LoginResponseDto("t",null); assertNull(dto.getMessage()); } // inline
}