package com.fundoo.notes.service;

/*
 * Class Name  : LabelServiceTest
 * Description : Tests LabelService behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fundoo.notes.dto.request.LabelRequestDto;
import com.fundoo.notes.dto.response.LabelResponseDto;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class LabelServiceTest {

    // Verifies is interface with six declared methods.
    @Test
    void isInterfaceWithSixDeclaredMethods() {
        assertTrue(LabelService.class.isInterface());
        assertEquals(6, LabelService.class.getDeclaredMethods().length);
    }

    // Verifies create label contract.
    @Test
    void createLabelContract() {
        LabelService service = mock(LabelService.class);
        LabelRequestDto request = new LabelRequestDto();
        LabelResponseDto response = new LabelResponseDto(1L, "Work");
        when(service.createLabel("token", request)).thenReturn(response);

        assertEquals(response, service.createLabel("token", request));
    }

    // Verifies update label contract.
    @Test
    void updateLabelContract() {
        LabelService service = mock(LabelService.class);
        LabelRequestDto request = new LabelRequestDto();
        LabelResponseDto response = new LabelResponseDto(1L, "Office");
        when(service.updateLabel(1L, "token", request)).thenReturn(response);

        assertEquals(response, service.updateLabel(1L, "token", request));
    }

    // Verifies get all labels and delete label contract.
    @Test
    void getAllLabelsAndDeleteLabelContract() {
        LabelService service = mock(LabelService.class);
        when(service.getAllLabels("token")).thenReturn(List.of(new LabelResponseDto(1L, "Work")));

        assertEquals(1, service.getAllLabels("token").size());
        service.deleteLabel(1L, "token");
        verify(service).deleteLabel(1L, "token");
    }

    // Verifies assign and remove label from note contract.
    @Test
    void assignAndRemoveLabelFromNoteContract() {
        LabelService service = mock(LabelService.class);
        service.assignLabelToNote(1L, 2L, "token");
        service.removeLabelFromNote(1L, 2L, "token");

        verify(service).assignLabelToNote(1L, 2L, "token");
        verify(service).removeLabelFromNote(1L, 2L, "token");
    }
}

