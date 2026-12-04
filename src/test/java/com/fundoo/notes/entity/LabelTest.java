package com.fundoo.notes.entity;

/*
 * Class Name  : LabelTest
 * Description : Tests Label behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class LabelTest {

    // Verifies creates label with parameterized constructor.
    @Test
    void createsLabelWithParameterizedConstructor() {
        User user = new User("Utkarsh", "user@example.com", "secret");
        Label label = new Label("Work", user);

        assertEquals("Work", label.getName());
        assertEquals(user, label.getUser());
    }

    // Verifies sets and gets label fields.
    @Test
    void setsAndGetsLabelFields() {
        Label label = new Label();
        assertNull(label.getId());
        assertNull(label.getName());
        assertNull(label.getUser());

        User user = new User();
        user.setId(3L);

        label.setId(5L);
        label.setName("Personal");
        label.setUser(user);

        assertEquals(5L, label.getId());
        assertEquals("Personal", label.getName());
        assertEquals(user, label.getUser());
    }

    // Verifies defaults to null fields with empty constructor.
    @Test
    void defaultsToNullFieldsWithEmptyConstructor() {
        Label label = new Label();
        assertNull(label.getId());
        assertNull(label.getName());
        assertNull(label.getUser());
    }

    // Verifies updates label name via setter.
    @Test
    void updatesLabelNameViaSetter() {
        Label label = new Label("Old", new User());
        label.setName("Updated");
        assertEquals("Updated", label.getName());
    }

    // Verifies updates label owner via setter.
    @Test
    void updatesLabelOwnerViaSetter() {
        User u1 = new User("A", "a@example.com", "p");
        User u2 = new User("B", "b@example.com", "p");
        Label label = new Label("Tag", u1);
        label.setUser(u2);
        assertEquals(u2, label.getUser());
    }
}

