package com.fundoo.notes.service;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Modifier;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : NoteServiceTest
 * Description : Verifies NoteService service contract methods.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class NoteServiceTest {
    // Is an interface.
    @Test void shouldBeInterface() { assertTrue(NoteService.class.isInterface()); }
    /* Is public. */
    @Test void shouldBePublic() { assertTrue(Modifier.isPublic(NoteService.class.getModifiers())); }
    // Declares expected method count (at least).
    @Test void shouldDeclareMethods() { assertTrue(NoteService.class.getDeclaredMethods().length >= 8); }
    /* Declares createNote. */
    @Test void shouldDeclareCreateNote() { boolean found=java.util.Arrays.stream(NoteService.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("createNote") && x.getParameterCount()==2); assertTrue(found); }
    /* Declares getAllNotes. */
    @Test void shouldDeclareGetAllNotes() { boolean found=java.util.Arrays.stream(NoteService.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("getAllNotes") && x.getParameterCount()==1); assertTrue(found); }
}
