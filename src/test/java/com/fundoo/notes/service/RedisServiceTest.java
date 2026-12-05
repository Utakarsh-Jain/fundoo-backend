package com.fundoo.notes.service;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Modifier;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : RedisServiceTest
 * Description : Verifies RedisService service contract methods.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class RedisServiceTest {
    // Is an interface.
    @Test void shouldBeInterface() { assertTrue(RedisService.class.isInterface()); }
    /* Is public. */
    @Test void shouldBePublic() { assertTrue(Modifier.isPublic(RedisService.class.getModifiers())); }
    // Declares expected method count (at least).
    @Test void shouldDeclareMethods() { assertTrue(RedisService.class.getDeclaredMethods().length >= 5); }
    /* Declares save. */
    @Test void shouldDeclareSave() { boolean found=java.util.Arrays.stream(RedisService.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("save") && x.getParameterCount()==3); assertTrue(found); }
    /* Declares get. */
    @Test void shouldDeclareGet() { boolean found=java.util.Arrays.stream(RedisService.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("get") && x.getParameterCount()==1); assertTrue(found); }
}
