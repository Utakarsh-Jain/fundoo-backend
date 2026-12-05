package com.fundoo.notes.service;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Modifier;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : EmailServiceTest
 * Description : Verifies EmailService service contract methods.
 * Author      : Utakarsh Jain
 * Date        : 26/11/2026
 */
class EmailServiceTest {
    // Is an interface.
    @Test void shouldBeInterface() { assertTrue(EmailService.class.isInterface()); }
    /* Is public. */
    @Test void shouldBePublic() { assertTrue(Modifier.isPublic(EmailService.class.getModifiers())); }
    // Declares expected method count (at least).
    @Test void shouldDeclareMethods() { assertTrue(EmailService.class.getDeclaredMethods().length >= 2); }
    /* Declares sendVerificationEmail. */
    @Test void shouldDeclareSendVerificationEmail() { boolean found=java.util.Arrays.stream(EmailService.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("sendVerificationEmail") && x.getParameterCount()==2); assertTrue(found); }
    /* Declares sendPasswordResetEmail. */
    @Test void shouldDeclareSendPasswordResetEmail() { boolean found=java.util.Arrays.stream(EmailService.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("sendPasswordResetEmail") && x.getParameterCount()==2); assertTrue(found); }
}
