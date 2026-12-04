package com.fundoo.notes.repository;

/*
 * Class Name  : AttachmentRepositoryTest
 * Description : Tests AttachmentRepository behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fundoo.notes.entity.Attachment;
import com.fundoo.notes.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class AttachmentRepositoryTest {

    @Autowired
    private AttachmentRepository attachmentRepository;

    @Autowired
    private UserRepository userRepository;

    private User createTestUser() {
        User user = new User("Utkarsh", "utkarsh-" + UUID.randomUUID() + "@example.com", "password");
        return userRepository.save(user);
    }

    // Verifies finds attachments by user ordered by uploaded at desc.
    @Test
    void findsAttachmentsByUserOrderedByUploadedAtDesc() {
        User user = createTestUser();
        LocalDateTime older = LocalDateTime.now().minusHours(2);
        LocalDateTime newer = LocalDateTime.now().minusHours(1);

        attachmentRepository.save(new Attachment(
                user, "old.txt", "old-" + UUID.randomUUID() + ".txt", "text/plain", 10L, "/tmp/old.txt", older));
        attachmentRepository.save(new Attachment(
                user, "new.txt", "new-" + UUID.randomUUID() + ".txt", "text/plain", 20L, "/tmp/new.txt", newer));

        List<Attachment> results = attachmentRepository.findByUserIdOrderByUploadedAtDesc(user.getId());

        assertEquals(2, results.size());
        assertEquals("new.txt", results.get(0).getOriginalFileName());
        assertEquals("old.txt", results.get(1).getOriginalFileName());
    }

    // Verifies finds attachment by id and user id.
    @Test
    void findsAttachmentByIdAndUserId() {
        User owner = createTestUser();
        User other = createTestUser();

        Attachment saved = attachmentRepository.save(new Attachment(
                owner, "doc.pdf", "doc-" + UUID.randomUUID() + ".pdf", "application/pdf", 50L, "/tmp/doc.pdf", LocalDateTime.now()));

        Optional<Attachment> found = attachmentRepository.findByIdAndUserId(saved.getId(), owner.getId());
        Optional<Attachment> notOwned = attachmentRepository.findByIdAndUserId(saved.getId(), other.getId());

        assertTrue(found.isPresent());
        assertEquals("doc.pdf", found.get().getOriginalFileName());
        assertTrue(notOwned.isEmpty());
    }

    // Verifies returns empty list when user has no attachments.
    @Test
    void returnsEmptyListWhenUserHasNoAttachments() {
        User user = createTestUser();
        assertTrue(attachmentRepository.findByUserIdOrderByUploadedAtDesc(user.getId()).isEmpty());
    }

    // Verifies deletes attachment by id.
    @Test
    void deletesAttachmentById() {
        User user = createTestUser();
        Attachment saved = attachmentRepository.save(new Attachment(
                user, "temp.txt", "temp-" + UUID.randomUUID() + ".txt", "text/plain", 5L, "/tmp/temp.txt", LocalDateTime.now()));
        attachmentRepository.deleteById(saved.getId());
        assertTrue(attachmentRepository.findById(saved.getId()).isEmpty());
    }

    // Verifies isolates attachments between users.
    @Test
    void isolatesAttachmentsBetweenUsers() {
        User u1 = createTestUser();
        User u2 = createTestUser();
        attachmentRepository.save(new Attachment(
                u1, "a.txt", "a-" + UUID.randomUUID() + ".txt", "text/plain", 5L, "/tmp/a.txt", LocalDateTime.now()));
        assertEquals(1, attachmentRepository.findByUserIdOrderByUploadedAtDesc(u1.getId()).size());
        assertTrue(attachmentRepository.findByUserIdOrderByUploadedAtDesc(u2.getId()).isEmpty());
    }
}

