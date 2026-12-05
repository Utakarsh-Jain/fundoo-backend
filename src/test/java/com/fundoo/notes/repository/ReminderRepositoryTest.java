package com.fundoo.notes.repository;
import org.junit.jupiter.api.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : ReminderRepositoryTest
 * Description : Verifies ReminderRepository contract shape.
 * Author      : Utakarsh Jain
 * Date        : 26/11/2026
 */
class ReminderRepositoryTest {
    // Extends JpaRepository.
    @Test void shouldExtendJpaRepository() { assertTrue(JpaRepository.class.isAssignableFrom(ReminderRepository.class)); }
    /* Declares findByUserIdOrderByReminderTimeAsc. */
    @Test void shouldDeclareFindByUserIdOrderByReminderTimeAsc() throws Exception { assertNotNull(ReminderRepository.class.getMethod("findByUserIdOrderByReminderTimeAsc", Long.class)); }
    // Declares findByIdAndUserId.
    @Test void shouldDeclareFindByIdAndUserId() throws Exception { assertNotNull(ReminderRepository.class.getMethod("findByIdAndUserId", Long.class, Long.class)); }
    /* Declares findByNoteIdAndUserId. */
    @Test void shouldDeclareFindByNoteIdAndUserId() throws Exception { assertNotNull(ReminderRepository.class.getMethod("findByNoteIdAndUserId", Long.class, Long.class)); }
    // Is an interface.
    @Test void shouldBeInterface() { assertTrue(ReminderRepository.class.isInterface()); } // inline
}
