package com.fundoo.notes.dto.response;
import org.junit.jupiter.api.Test; import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : LabelResponseDtoTest
 * Description : Verifies LabelResponseDto constructors and accessors.
 * Author      : Utakarsh Jain
 * Date        : 25/11/2026
 */
class LabelResponseDtoTest {
    // Stores constructor values.
    @Test void shouldCreateDtoWithConstructor(){ LabelResponseDto dto=new LabelResponseDto(1L,"work"); assertEquals(1L,dto.getId()); assertEquals("work",dto.getName()); }
    /* Setters update values. */
    @Test void shouldUpdateFieldsUsingSetters(){ LabelResponseDto dto=new LabelResponseDto(); dto.setId(2L); dto.setName("home"); assertEquals(2L,dto.getId()); assertEquals("home",dto.getName()); }
    // Default constructor empty.
    @Test void shouldCreateEmptyDto(){ LabelResponseDto dto=new LabelResponseDto(); assertNull(dto.getId()); assertNull(dto.getName()); }
    /* Allows null name. */
    @Test void shouldAllowNullName(){ LabelResponseDto dto=new LabelResponseDto(1L,null); assertNull(dto.getName()); }
    // Stores id.
    @Test void shouldStoreId(){ LabelResponseDto dto=new LabelResponseDto(); dto.setId(9L); assertEquals(9L,dto.getId()); } // inline
}