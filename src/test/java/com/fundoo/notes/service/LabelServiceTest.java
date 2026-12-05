package com.fundoo.notes.service;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Modifier;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : LabelServiceTest
 * Description : Verifies LabelService service contract methods.
 * Author      : Utakarsh Jain
 * Date        : 25/11/2026
 */
class LabelServiceTest {
    // Is an interface.
    @Test void shouldBeInterface() { assertTrue(LabelService.class.isInterface()); }
    /* Is public. */
    @Test void shouldBePublic() { assertTrue(Modifier.isPublic(LabelService.class.getModifiers())); }
    // Declares expected method count (at least).
    @Test void shouldDeclareMethods() { assertTrue(LabelService.class.getDeclaredMethods().length >= 6); }
    /* Declares createLabel. */
    @Test void shouldDeclareCreateLabel() { boolean found=java.util.Arrays.stream(LabelService.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("createLabel") && x.getParameterCount()==2); assertTrue(found); }
    /* Declares updateLabel. */
    @Test void shouldDeclareUpdateLabel() { boolean found=java.util.Arrays.stream(LabelService.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("updateLabel") && x.getParameterCount()==3); assertTrue(found); }
}
