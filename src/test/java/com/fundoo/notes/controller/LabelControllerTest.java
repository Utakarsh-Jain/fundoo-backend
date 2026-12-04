package com.fundoo.notes.controller;

/*
 * Class Name  : LabelControllerTest
 * Description : Tests LabelController behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fundoo.notes.dto.request.LabelRequestDto;
import com.fundoo.notes.dto.response.LabelResponseDto;
import com.fundoo.notes.service.LabelService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LabelControllerTest {

    @Mock
    private LabelService labelService;

    @InjectMocks
    private LabelController labelController;

    // Verifies update label delegates to service and returns ok.
    @Test
    void updateLabelDelegatesToServiceAndReturnsOk() {
        LabelRequestDto request = new LabelRequestDto();
        request.setName("Office");
        LabelResponseDto response = new LabelResponseDto(10L, "Office");

        when(labelService.updateLabel(10L, "Bearer token", request))
                .thenReturn(response);

        ResponseEntity<LabelResponseDto> result =
                labelController.updateLabel(10L, request, "Bearer token");

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(10L, result.getBody().getId());
        assertEquals("Office", result.getBody().getName());
    }

    // Verifies create label delegates to service and returns created.
    @Test
    void createLabelDelegatesToServiceAndReturnsCreated() {
        LabelRequestDto request = new LabelRequestDto();
        request.setName("Work");
        LabelResponseDto response = new LabelResponseDto(1L, "Work");
        when(labelService.createLabel("Bearer token", request)).thenReturn(response);

        ResponseEntity<LabelResponseDto> result =
                labelController.createLabel(request, "Bearer token");

        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        assertEquals("Work", result.getBody().getName());
    }

    // Verifies get all labels delegates to service and returns ok.
    @Test
    void getAllLabelsDelegatesToServiceAndReturnsOk() {
        when(labelService.getAllLabels("Bearer token"))
                .thenReturn(List.of(new LabelResponseDto(1L, "Work")));

        ResponseEntity<List<LabelResponseDto>> result =
                labelController.getAllLabels("Bearer token");

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(1, result.getBody().size());
    }

    // Verifies delete label delegates to service and returns no content.
    @Test
    void deleteLabelDelegatesToServiceAndReturnsNoContent() {
        ResponseEntity<Void> result =
                labelController.deleteLabel(10L, "Bearer token");

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
        verify(labelService).deleteLabel(10L, "Bearer token");
    }

    // Verifies assign and remove label to note return no content.
    @Test
    void assignAndRemoveLabelToNoteReturnNoContent() {
        ResponseEntity<Void> assignResult =
                labelController.assignLabelToNote(10L, 20L, "Bearer token");
        ResponseEntity<Void> removeResult =
                labelController.removeLabelFromNote(10L, 20L, "Bearer token");

        assertEquals(HttpStatus.NO_CONTENT, assignResult.getStatusCode());
        assertEquals(HttpStatus.NO_CONTENT, removeResult.getStatusCode());
        verify(labelService).assignLabelToNote(10L, 20L, "Bearer token");
        verify(labelService).removeLabelFromNote(10L, 20L, "Bearer token");
    }
}

