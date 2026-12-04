package com.fundoo.notes.service;

/*
 * Class Name  : AttachmentServiceTest
 * Description : Tests AttachmentService behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fundoo.notes.dto.response.AttachmentResponseDto;
import org.junit.jupiter.api.Test;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class AttachmentServiceTest {

    // Verifies is interface with four declared methods.
    @Test
    void isInterfaceWithFourDeclaredMethods() {
        assertTrue(AttachmentService.class.isInterface());
        assertEquals(4, AttachmentService.class.getDeclaredMethods().length);
    }

    // Verifies upload attachment contract returns metadata.
    @Test
    void uploadAttachmentContractReturnsMetadata() {
        AttachmentService service = mock(AttachmentService.class);
        MultipartFile file = mock(MultipartFile.class);
        AttachmentResponseDto dto = new AttachmentResponseDto();
        when(service.uploadAttachment(file, "Bearer token")).thenReturn(dto);

        assertEquals(dto, service.uploadAttachment(file, "Bearer token"));
        verify(service).uploadAttachment(file, "Bearer token");
    }

    // Verifies get all attachments contract returns list.
    @Test
    void getAllAttachmentsContractReturnsList() {
        AttachmentService service = mock(AttachmentService.class);
        AttachmentResponseDto dto = new AttachmentResponseDto();
        when(service.getAllAttachments("Bearer token")).thenReturn(List.of(dto));

        assertEquals(1, service.getAllAttachments("Bearer token").size());
        verify(service).getAllAttachments("Bearer token");
    }

    // Verifies get attachment contract returns single metadata.
    @Test
    void getAttachmentContractReturnsSingleMetadata() {
        AttachmentService service = mock(AttachmentService.class);
        AttachmentResponseDto dto = new AttachmentResponseDto();
        when(service.getAttachment(1L, "Bearer token")).thenReturn(dto);

        assertEquals(dto, service.getAttachment(1L, "Bearer token"));
        verify(service).getAttachment(1L, "Bearer token");
    }

    // Verifies download attachment contract returns bytes.
    @Test
    void downloadAttachmentContractReturnsBytes() {
        AttachmentService service = mock(AttachmentService.class);
        when(service.downloadAttachment(1L, "Bearer token")).thenReturn(new byte[]{1, 2});

        assertArrayEquals(new byte[]{1, 2}, service.downloadAttachment(1L, "Bearer token"));
        verify(service).downloadAttachment(1L, "Bearer token");
    }
}

