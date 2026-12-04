package com.fundoo.notes.entity;

/*
 * Class Name  : AttachmentTest
 * Description : Tests Attachment behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class AttachmentTest {

    // Verifies creates attachment with parameterized constructor.
    @Test
    void createsAttachmentWithParameterizedConstructor() {
        User user = new User("Utkarsh", "user@example.com", "secret");
        user.setId(1L);
        LocalDateTime now = LocalDateTime.now();

        Attachment attachment = new Attachment(
                user,
                "doc.pdf",
                "uuid-doc.pdf",
                "application/pdf",
                2048L,
                "/uploads/uuid-doc.pdf",
                now
        );

        assertEquals(user, attachment.getUser());
        assertEquals("doc.pdf", attachment.getOriginalFileName());
        assertEquals("uuid-doc.pdf", attachment.getStoredFileName());
        assertEquals("application/pdf", attachment.getContentType());
        assertEquals(2048L, attachment.getFileSize());
        assertEquals("/uploads/uuid-doc.pdf", attachment.getFilePath());
        assertEquals(now, attachment.getUploadedAt());
    }

    // Verifies sets and gets attachment fields.
    @Test
    void setsAndGetsAttachmentFields() {
        Attachment attachment = new Attachment();
        assertNull(attachment.getId());

        User user = new User();
        user.setId(2L);
        LocalDateTime uploadedAt = LocalDateTime.of(2026, 12, 4, 10, 0);

        attachment.setId(10L);
        attachment.setUser(user);
        attachment.setOriginalFileName("note.txt");
        attachment.setStoredFileName("stored.txt");
        attachment.setContentType("text/plain");
        attachment.setFileSize(128L);
        attachment.setFilePath("/tmp/stored.txt");
        attachment.setUploadedAt(uploadedAt);

        assertEquals(10L, attachment.getId());
        assertEquals(user, attachment.getUser());
        assertEquals("note.txt", attachment.getOriginalFileName());
        assertEquals("stored.txt", attachment.getStoredFileName());
        assertEquals("text/plain", attachment.getContentType());
        assertEquals(128L, attachment.getFileSize());
        assertEquals("/tmp/stored.txt", attachment.getFilePath());
        assertEquals(uploadedAt, attachment.getUploadedAt());
    }

    // Verifies defaults to null fields with empty constructor.
    @Test
    void defaultsToNullFieldsWithEmptyConstructor() {
        Attachment attachment = new Attachment();
        assertNull(attachment.getOriginalFileName());
        assertNull(attachment.getStoredFileName());
        assertNull(attachment.getContentType());
        assertNull(attachment.getFileSize());
        assertNull(attachment.getFilePath());
        assertNull(attachment.getUploadedAt());
    }

    // Verifies updates file size and content type independently.
    @Test
    void updatesFileSizeAndContentTypeIndependently() {
        Attachment attachment = new Attachment();
        attachment.setContentType("image/jpeg");
        attachment.setFileSize(4096L);
        assertEquals("image/jpeg", attachment.getContentType());
        assertEquals(4096L, attachment.getFileSize());
    }

    // Verifies updates user association via setter.
    @Test
    void updatesUserAssociationViaSetter() {
        Attachment attachment = new Attachment();
        User u1 = new User("A", "a@example.com", "p");
        User u2 = new User("B", "b@example.com", "p");
        attachment.setUser(u1);
        attachment.setUser(u2);
        assertEquals("b@example.com", attachment.getUser().getEmail());
    }
}

