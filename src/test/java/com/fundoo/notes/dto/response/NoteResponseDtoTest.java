package com.fundoo.notes.dto.response;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : NoteResponseDtoTest
 * Description : Verifies NoteResponseDto constructors and accessors.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class NoteResponseDtoTest {
    // Stores constructor values.
    @Test void shouldCreateDtoWithConstructor(){ NoteResponseDto dto=new NoteResponseDto(1L,"T","D",true,false,false, List.of()); assertEquals(1L,dto.getId()); assertEquals("T",dto.getTitle()); }
    /* Stores flags and labels. */
    @Test void shouldStoreFlagsAndLabels(){ LabelResponseDto label=new LabelResponseDto(1L,"work"); NoteResponseDto dto=new NoteResponseDto(1L,"T","D",true,false,true, List.of(label)); assertTrue(dto.isPinned()); assertEquals(1,dto.getLabels().size()); }
    // Setters update fields.
    @Test void shouldUpdateFieldsUsingSetters(){ NoteResponseDto dto=new NoteResponseDto(); dto.setId(5L); dto.setTitle("X"); dto.setDescription("Y"); assertEquals(5L,dto.getId()); assertEquals("Y",dto.getDescription()); }
    /* Boolean setters work. */
    @Test void shouldUpdateBooleanFlags(){ NoteResponseDto dto=new NoteResponseDto(); dto.setPinned(true); dto.setArchived(true); dto.setTrashed(false); assertTrue(dto.isArchived()); assertFalse(dto.isTrashed()); }
    // Default constructor creates empty dto.
    @Test void shouldCreateEmptyDto(){ NoteResponseDto dto=new NoteResponseDto(); assertNull(dto.getId()); assertNull(dto.getTitle()); assertFalse(dto.isPinned()); } // inline: default false
}