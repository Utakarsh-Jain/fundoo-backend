package com.fundoo.notes.service;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Modifier;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : ReminderServiceTest
 * Description : Verifies ReminderService service contract methods.
 * Author      : Utakarsh Jain
 * Date        : 26/11/2026
 */
class ReminderServiceTest {
    // Is an interface.
    @Test void shouldBeInterface() { assertTrue(ReminderService.class.isInterface()); }
    /* Is public. */
    @Test void shouldBePublic() { assertTrue(Modifier.isPublic(ReminderService.class.getModifiers())); }
    // Declares expected method count (at least).
    @Test void shouldDeclareMethods() { assertTrue(ReminderService.class.getDeclaredMethods().length >= 4); }
    /* Declares createReminder. */
    @Test void shouldDeclareCreateReminder() { boolean found=java.util.Arrays.stream(ReminderService.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("createReminder") && x.getParameterCount()==2); assertTrue(found); }
    /* Declares getAllReminders. */
    @Test void shouldDeclareGetAllReminders() { boolean found=java.util.Arrays.stream(ReminderService.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("getAllReminders") && x.getParameterCount()==1); assertTrue(found); }
}
