package com.fundoo.notes.dto.response;

/*
 * Class Name  : AttachmentResponseDtoTest
 * Description : Tests AttachmentResponseDto behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class AttachmentResponseDtoTest {

    // Verifies initializes all fields via parameterized constructor.
    @Test
    void initializesAllFieldsViaParameterizedConstructor() {
        LocalDateTime now = LocalDateTime.now();
        AttachmentResponseDto dto = new AttachmentResponseDto(1L, "doc.pdf", "application/pdf", 1024L, now);

        assertEquals(1L, dto.getId());
        assertEquals("doc.pdf", dto.getOriginalFileName());
        assertEquals("application/pdf", dto.getContentType());
        assertEquals(1024L, dto.getFileSize());
        assertEquals(now, dto.getUploadedAt());
    }

    // Verifies defaults to null fields with no arg constructor.
    @Test
    void defaultsToNullFieldsWithNoArgConstructor() {
        AttachmentResponseDto empty = new AttachmentResponseDto();
        assertNull(empty.getId());
        assertNull(empty.getOriginalFileName());
        assertNull(empty.getContentType());
        assertNull(empty.getFileSize());
        assertNull(empty.getUploadedAt());
    }

    // Verifies updates id and file name via setters.
    @Test
    void updatesIdAndFileNameViaSetters() {
        AttachmentResponseDto dto = new AttachmentResponseDto();
        dto.setId(2L);
        dto.setOriginalFileName("img.png");

        assertEquals(2L, dto.getId());
        assertEquals("img.png", dto.getOriginalFileName());
    }

    // Verifies updates content type and file size via setters.
    @Test
    void updatesContentTypeAndFileSizeViaSetters() {
        AttachmentResponseDto dto = new AttachmentResponseDto();
        dto.setContentType("image/png");
        dto.setFileSize(2048L);

        assertEquals("image/png", dto.getContentType());
        assertEquals(2048L, dto.getFileSize());
    }

    // Verifies updates uploaded at via setter.
    @Test
    void updatesUploadedAtViaSetter() {
        AttachmentResponseDto dto = new AttachmentResponseDto();
        LocalDateTime later = LocalDateTime.of(2026, 12, 4, 12, 0);
        dto.setUploadedAt(later);

        assertEquals(later, dto.getUploadedAt());
    }
}

