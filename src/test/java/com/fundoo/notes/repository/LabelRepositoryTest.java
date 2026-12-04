package com.fundoo.notes.repository;

/*
 * Class Name  : LabelRepositoryTest
 * Description : Tests LabelRepository behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fundoo.notes.entity.Label;
import com.fundoo.notes.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class LabelRepositoryTest {

    @Autowired
    private LabelRepository labelRepository;

    @Autowired
    private UserRepository userRepository;

    private User createTestUser() {
        User user = new User("Utkarsh", "utkarsh-" + UUID.randomUUID() + "@example.com", "password");
        return userRepository.save(user);
    }

    // Verifies finds labels by user and name ignore case.
    @Test
    void findsLabelsByUserAndNameIgnoreCase() {
        User user = createTestUser();
        Label work = labelRepository.save(new Label("Work", user));
        Label home = labelRepository.save(new Label("Home", user));

        List<Label> labels = labelRepository.findByUserId(user.getId());
        Optional<Label> exact = labelRepository.findByNameAndUserId("Work", user.getId());
        Optional<Label> ignoreCase = labelRepository.findByNameIgnoreCaseAndUserId("work", user.getId());

        assertEquals(2, labels.size());
        assertTrue(exact.isPresent());
        assertTrue(ignoreCase.isPresent());
        assertEquals(work.getId(), ignoreCase.get().getId());
        assertFalse(labelRepository.existsByNameIgnoreCaseAndUserIdAndIdNot("WORK", user.getId(), work.getId()));
        assertTrue(labelRepository.existsByNameIgnoreCaseAndUserIdAndIdNot("WORK", user.getId(), home.getId()));
    }

    // Verifies returns empty when label name not found.
    @Test
    void returnsEmptyWhenLabelNameNotFound() {
        User user = createTestUser();
        assertTrue(labelRepository.findByNameAndUserId("Missing", user.getId()).isEmpty());
    }

    // Verifies isolates labels between users.
    @Test
    void isolatesLabelsBetweenUsers() {
        User u1 = createTestUser();
        User u2 = createTestUser();
        labelRepository.save(new Label("Work", u1));
        assertEquals(1, labelRepository.findByUserId(u1.getId()).size());
        assertTrue(labelRepository.findByUserId(u2.getId()).isEmpty());
    }

    // Verifies updates label name and persists.
    @Test
    void updatesLabelNameAndPersists() {
        User user = createTestUser();
        Label label = labelRepository.save(new Label("Old", user));
        label.setName("New");
        labelRepository.save(label);
        assertTrue(labelRepository.findByNameAndUserId("New", user.getId()).isPresent());
    }

    // Verifies deletes label by id.
    @Test
    void deletesLabelById() {
        User user = createTestUser();
        Label label = labelRepository.save(new Label("Temp", user));
        labelRepository.deleteById(label.getId());
        assertTrue(labelRepository.findById(label.getId()).isEmpty());
    }
}

