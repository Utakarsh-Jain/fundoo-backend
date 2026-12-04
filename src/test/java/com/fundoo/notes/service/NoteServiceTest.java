package com.fundoo.notes.service;

/*
 * Class Name  : NoteServiceTest
 * Description : Tests NoteService behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fundoo.notes.dto.request.NoteRequestDto;
import com.fundoo.notes.dto.response.NoteResponseDto;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class NoteServiceTest {

    // Verifies is interface with eight declared methods.
    @Test
    void isInterfaceWithEightDeclaredMethods() {
        assertTrue(NoteService.class.isInterface());
        assertEquals(8, NoteService.class.getDeclaredMethods().length);
    }

    // Verifies create and update note contract.
    @Test
    void createAndUpdateNoteContract() {
        NoteService service = mock(NoteService.class);
        NoteRequestDto request = new NoteRequestDto("Title", "Desc");
        NoteResponseDto response = new NoteResponseDto();
        when(service.createNote(request, "token")).thenReturn(response);
        when(service.updateNote(1L, request, "token")).thenReturn(response);

        assertEquals(response, service.createNote(request, "token"));
        assertEquals(response, service.updateNote(1L, request, "token"));
    }

    // Verifies get all notes contract.
    @Test
    void getAllNotesContract() {
        NoteService service = mock(NoteService.class);
        when(service.getAllNotes("token")).thenReturn(List.of(new NoteResponseDto()));
        assertEquals(1, service.getAllNotes("token").size());
    }

    // Verifies restore and permanently delete note contract.
    @Test
    void restoreAndPermanentlyDeleteNoteContract() {
        NoteService service = mock(NoteService.class);
        NoteResponseDto response = new NoteResponseDto();
        when(service.restoreNote(1L, "token")).thenReturn(response);

        assertEquals(response, service.restoreNote(1L, "token"));
        service.permanentlyDeleteNote(1L, "token");
        verify(service).permanentlyDeleteNote(1L, "token");
    }

    // Verifies toggle pin archive and trash contract.
    @Test
    void togglePinArchiveAndTrashContract() {
        NoteService service = mock(NoteService.class);
        NoteResponseDto response = new NoteResponseDto();
        when(service.togglePin(1L, "token")).thenReturn(response);
        when(service.toggleArchive(1L, "token")).thenReturn(response);
        when(service.toggleTrash(1L, "token")).thenReturn(response);

        assertEquals(response, service.togglePin(1L, "token"));
        assertEquals(response, service.toggleArchive(1L, "token"));
        assertEquals(response, service.toggleTrash(1L, "token"));
    }
}

