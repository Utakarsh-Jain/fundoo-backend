package com.fundoo.notes.service;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Modifier;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : UserServiceTest
 * Description : Verifies UserService service contract methods.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class UserServiceTest {
    // Is an interface.
    @Test void shouldBeInterface() { assertTrue(UserService.class.isInterface()); }
    /* Is public. */
    @Test void shouldBePublic() { assertTrue(Modifier.isPublic(UserService.class.getModifiers())); }
    // Declares expected method count (at least).
    @Test void shouldDeclareMethods() { assertTrue(UserService.class.getDeclaredMethods().length >= 2); }
    /* Declares register. */
    @Test void shouldDeclareRegister() { boolean found=java.util.Arrays.stream(UserService.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("register") && x.getParameterCount()==1); assertTrue(found); }
    /* Declares login. */
    @Test void shouldDeclareLogin() { boolean found=java.util.Arrays.stream(UserService.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("login") && x.getParameterCount()==1); assertTrue(found); }
}
