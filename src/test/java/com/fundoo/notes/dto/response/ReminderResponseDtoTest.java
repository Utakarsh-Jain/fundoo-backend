package com.fundoo.notes.dto.response;
import org.junit.jupiter.api.Test; import java.time.LocalDateTime; import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : ReminderResponseDtoTest
 * Description : Verifies ReminderResponseDto constructors and accessors.
 * Author      : Utakarsh Jain
 * Date        : 26/11/2026
 */
class ReminderResponseDtoTest {
    // Stores constructor values.
    @Test void shouldCreateDtoWithConstructor(){ LocalDateTime t=LocalDateTime.now().plusHours(1); ReminderResponseDto dto=new ReminderResponseDto(1L,2L,"Title",t); assertEquals(1L,dto.getId()); assertEquals(2L,dto.getNoteId()); }
    /* Stores title and time. */
    @Test void shouldStoreTitleAndTime(){ LocalDateTime t=LocalDateTime.now().plusHours(1); ReminderResponseDto dto=new ReminderResponseDto(1L,2L,"Title",t); assertEquals("Title",dto.getNoteTitle()); assertEquals(t,dto.getReminderTime()); }
    // Setters update values.
    @Test void shouldUpdateFieldsUsingSetters(){ ReminderResponseDto dto=new ReminderResponseDto(); dto.setId(3L); dto.setNoteId(4L); dto.setNoteTitle("N"); assertEquals(3L,dto.getId()); assertEquals("N",dto.getNoteTitle()); }
    /* Setter updates reminder time. */
    @Test void shouldUpdateReminderTime(){ ReminderResponseDto dto=new ReminderResponseDto(); LocalDateTime t=LocalDateTime.now().plusDays(1); dto.setReminderTime(t); assertEquals(t,dto.getReminderTime()); }
    // Default constructor empty.
    @Test void shouldCreateEmptyDto(){ ReminderResponseDto dto=new ReminderResponseDto(); assertNull(dto.getId()); assertNull(dto.getNoteTitle()); } // inline
}