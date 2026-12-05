package com.fundoo.notes.service;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Modifier;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : AuthServiceTest
 * Description : Verifies AuthService service contract methods.
 * Author      : Utakarsh Jain
 * Date        : 26/11/2026
 */
class AuthServiceTest {
    // Is an interface.
    @Test void shouldBeInterface() { assertTrue(AuthService.class.isInterface()); }
    /* Is public. */
    @Test void shouldBePublic() { assertTrue(Modifier.isPublic(AuthService.class.getModifiers())); }
    // Declares expected method count (at least).
    @Test void shouldDeclareMethods() { assertTrue(AuthService.class.getDeclaredMethods().length >= 5); }
    /* Declares sendVerificationEmail. */
    @Test void shouldDeclareSendVerificationEmail() { boolean found=java.util.Arrays.stream(AuthService.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("sendVerificationEmail") && x.getParameterCount()==1); assertTrue(found); }
    /* Declares verifyEmail. */
    @Test void shouldDeclareVerifyEmail() { boolean found=java.util.Arrays.stream(AuthService.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("verifyEmail") && x.getParameterCount()==1); assertTrue(found); }
}
