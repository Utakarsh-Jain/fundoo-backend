package com.fundoo.notes.service;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Modifier;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : PasswordServiceTest
 * Description : Verifies PasswordService service contract methods.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class PasswordServiceTest {
    // Is an interface.
    @Test void shouldBeInterface() { assertTrue(PasswordService.class.isInterface()); }
    /* Is public. */
    @Test void shouldBePublic() { assertTrue(Modifier.isPublic(PasswordService.class.getModifiers())); }
    // Declares expected method count (at least).
    @Test void shouldDeclareMethods() { assertTrue(PasswordService.class.getDeclaredMethods().length >= 2); }
    /* Declares encodePassword. */
    @Test void shouldDeclareEncodePassword() { boolean found=java.util.Arrays.stream(PasswordService.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("encodePassword") && x.getParameterCount()==1); assertTrue(found); }
    /* Declares matchesPassword. */
    @Test void shouldDeclareMatchesPassword() { boolean found=java.util.Arrays.stream(PasswordService.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("matchesPassword") && x.getParameterCount()==2); assertTrue(found); }
}
