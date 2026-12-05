package com.fundoo.notes.entity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : LabelTest
 * Description : Verifies Label entity constructors and accessors.
 * Author      : Utakarsh Jain
 * Date        : 25/11/2026
 */
class LabelTest {
    // Stores constructor values.
    @Test void shouldStoreConstructorValues() { User u=new User(); Label l=new Label("work", u); assertEquals("work", l.getName()); assertSame(u, l.getUser()); }
    /* Setters update fields. */
    @Test void shouldUpdateFieldsUsingSetters() { Label l=new Label(); User u=new User(); l.setId(1L); l.setName("home"); l.setUser(u); assertEquals(1L,l.getId()); assertEquals("home",l.getName()); }
    // Default constructor creates empty entity.
    @Test void shouldCreateEmptyLabel() { Label l=new Label(); assertNull(l.getId()); assertNull(l.getName()); assertNull(l.getUser()); }
    /* Allows replacing user. */
    @Test void shouldReplaceUser() { Label l=new Label("work", new User()); User u2=new User(); l.setUser(u2); assertSame(u2, l.getUser()); }
    // Allows renaming.
    @Test void shouldRenameLabel() { Label l=new Label("old", new User()); l.setName("new"); assertEquals("new", l.getName()); } // inline: rename
}
