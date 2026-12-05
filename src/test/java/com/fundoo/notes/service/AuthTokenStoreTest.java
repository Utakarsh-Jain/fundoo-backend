package com.fundoo.notes.service;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Modifier;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : AuthTokenStoreTest
 * Description : Verifies AuthTokenStore service contract methods.
 * Author      : Utakarsh Jain
 * Date        : 26/11/2026
 */
class AuthTokenStoreTest {
    // Is an interface.
    @Test void shouldBeInterface() { assertTrue(AuthTokenStore.class.isInterface()); }
    /* Is public. */
    @Test void shouldBePublic() { assertTrue(Modifier.isPublic(AuthTokenStore.class.getModifiers())); }
    // Declares expected method count (at least).
    @Test void shouldDeclareMethods() { assertTrue(AuthTokenStore.class.getDeclaredMethods().length >= 6); }
    /* Declares saveVerificationToken. */
    @Test void shouldDeclareSaveVerificationToken() { boolean found=java.util.Arrays.stream(AuthTokenStore.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("saveVerificationToken") && x.getParameterCount()==2); assertTrue(found); }
    /* Declares consumeVerificationToken. */
    @Test void shouldDeclareConsumeVerificationToken() { boolean found=java.util.Arrays.stream(AuthTokenStore.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("consumeVerificationToken") && x.getParameterCount()==1); assertTrue(found); }
}
