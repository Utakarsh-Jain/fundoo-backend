package com.fundoo.notes.service;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Modifier;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : TokenServiceTest
 * Description : Verifies TokenService service contract methods.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */
class TokenServiceTest {
    // Is an interface.
    @Test void shouldBeInterface() { assertTrue(TokenService.class.isInterface()); }
    /* Is public. */
    @Test void shouldBePublic() { assertTrue(Modifier.isPublic(TokenService.class.getModifiers())); }
    // Declares expected method count (at least).
    @Test void shouldDeclareMethods() { assertTrue(TokenService.class.getDeclaredMethods().length >= 3); }
    /* Declares generateToken. */
    @Test void shouldDeclareGenerateToken() { boolean found=java.util.Arrays.stream(TokenService.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("generateToken") && x.getParameterCount()==1); assertTrue(found); }
    /* Declares extractSubject. */
    @Test void shouldDeclareExtractSubject() { boolean found=java.util.Arrays.stream(TokenService.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("extractSubject") && x.getParameterCount()==1); assertTrue(found); }
}
