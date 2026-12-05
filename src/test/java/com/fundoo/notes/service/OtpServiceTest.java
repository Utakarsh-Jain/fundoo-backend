package com.fundoo.notes.service;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Modifier;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : OtpServiceTest
 * Description : Verifies OtpService service contract methods.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class OtpServiceTest {
    // Is an interface.
    @Test void shouldBeInterface() { assertTrue(OtpService.class.isInterface()); }
    /* Is public. */
    @Test void shouldBePublic() { assertTrue(Modifier.isPublic(OtpService.class.getModifiers())); }
    // Declares expected method count (at least).
    @Test void shouldDeclareMethods() { assertTrue(OtpService.class.getDeclaredMethods().length >= 2); }
    /* Declares generateOtp. */
    @Test void shouldDeclareGenerateOtp() { boolean found=java.util.Arrays.stream(OtpService.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("generateOtp") && x.getParameterCount()==1); assertTrue(found); }
    /* Declares verifyOtp. */
    @Test void shouldDeclareVerifyOtp() { boolean found=java.util.Arrays.stream(OtpService.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("verifyOtp") && x.getParameterCount()==2); assertTrue(found); }
}
