package com.fundoo.notes.repository;

/*
 * Class Name  : ReminderRepositoryTest
 * Description : Tests ReminderRepository behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fundoo.notes.entity.Note;
import com.fundoo.notes.entity.Reminder;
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
class ReminderRepositoryTest {

    @Autowired
    private ReminderRepository reminderRepository;

    @Autowired
    private NoteRepository noteRepository;

    @Autowired
    private UserRepository userRepository;

    private User createTestUser() {
        User user = new User("Utkarsh", "utkarsh-" + UUID.randomUUID() + "@example.com", "password");
        return userRepository.save(user);
    }

    // Verifies finds reminders ordered and by ownership.
    @Test
    void findsRemindersOrderedAndByOwnership() {
        User owner = createTestUser();
        User other = createTestUser();
        Note note1 = noteRepository.save(new Note("Later", "Desc 1", owner));
        Note note2 = noteRepository.save(new Note("Earlier", "Desc 2", owner));

        LocalDateTime laterTime = LocalDateTime.now().plusHours(4);
        LocalDateTime earlierTime = LocalDateTime.now().plusHours(1);

        Reminder r1 = reminderRepository.save(new Reminder(note1, owner, laterTime));
        Reminder r2 = reminderRepository.save(new Reminder(note2, owner, earlierTime));

        List<Reminder> ordered = reminderRepository.findByUserIdOrderByReminderTimeAsc(owner.getId());
        Optional<Reminder> byIdAndUser = reminderRepository.findByIdAndUserId(r1.getId(), owner.getId());
        Optional<Reminder> notOwned = reminderRepository.findByIdAndUserId(r1.getId(), other.getId());
        Optional<Reminder> byNoteAndUser = reminderRepository.findByNoteIdAndUserId(note2.getId(), owner.getId());

        assertEquals(2, ordered.size());
        assertEquals(r2.getId(), ordered.get(0).getId());
        assertEquals(r1.getId(), ordered.get(1).getId());
        assertTrue(byIdAndUser.isPresent());
        assertTrue(notOwned.isEmpty());
        assertTrue(byNoteAndUser.isPresent());
        assertEquals(r2.getId(), byNoteAndUser.get().getId());
    }

    // Verifies returns empty list when user has no reminders.
    @Test
    void returnsEmptyListWhenUserHasNoReminders() {
        User user = createTestUser();
        assertTrue(reminderRepository.findByUserIdOrderByReminderTimeAsc(user.getId()).isEmpty());
    }

    // Verifies returns empty when note has no reminder.
    @Test
    void returnsEmptyWhenNoteHasNoReminder() {
        User user = createTestUser();
        Note note = noteRepository.save(new Note("Title", "Desc", user));
        assertTrue(reminderRepository.findByNoteIdAndUserId(note.getId(), user.getId()).isEmpty());
    }

    // Verifies updates reminder time and persists.
    @Test
    void updatesReminderTimeAndPersists() {
        User user = createTestUser();
        Note note = noteRepository.save(new Note("Title", "Desc", user));
        LocalDateTime initial = LocalDateTime.now().plusHours(2);
        LocalDateTime updated = LocalDateTime.now().plusHours(6);
        Reminder saved = reminderRepository.save(new Reminder(note, user, initial));
        saved.setReminderTime(updated);
        reminderRepository.save(saved);
        assertEquals(updated, reminderRepository.findById(saved.getId()).orElseThrow().getReminderTime());
    }

    // Verifies deletes reminder by id.
    @Test
    void deletesReminderById() {
        User user = createTestUser();
        Note note = noteRepository.save(new Note("Title", "Desc", user));
        Reminder saved = reminderRepository.save(new Reminder(note, user, LocalDateTime.now().plusHours(1)));
        reminderRepository.deleteById(saved.getId());
        assertTrue(reminderRepository.findById(saved.getId()).isEmpty());
    }
}

