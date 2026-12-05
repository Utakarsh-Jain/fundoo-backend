package com.fundoo.notes.repository;
import org.junit.jupiter.api.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : LabelRepositoryTest
 * Description : Verifies LabelRepository contract shape.
 * Author      : Utakarsh Jain
 * Date        : 25/11/2026
 */
class LabelRepositoryTest {
    // Extends JpaRepository.
    @Test void shouldExtendJpaRepository() { assertTrue(JpaRepository.class.isAssignableFrom(LabelRepository.class)); }
    /* Declares findByUserId. */
    @Test void shouldDeclareFindByUserId() throws Exception { assertNotNull(LabelRepository.class.getMethod("findByUserId", Long.class)); }
    // Declares findByNameAndUserId.
    @Test void shouldDeclareFindByNameAndUserId() throws Exception { assertNotNull(LabelRepository.class.getMethod("findByNameAndUserId", String.class, Long.class)); }
    /* Declares case-insensitive lookup. */
    @Test void shouldDeclareFindByNameIgnoreCaseAndUserId() throws Exception { assertNotNull(LabelRepository.class.getMethod("findByNameIgnoreCaseAndUserId", String.class, Long.class)); }
    // Declares duplicate-check method.
    @Test void shouldDeclareExistsByNameIgnoreCaseAndUserIdAndIdNot() throws Exception { assertNotNull(LabelRepository.class.getMethod("existsByNameIgnoreCaseAndUserIdAndIdNot", String.class, Long.class, Long.class)); } // inline
}
