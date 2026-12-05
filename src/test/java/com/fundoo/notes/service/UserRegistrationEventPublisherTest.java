package com.fundoo.notes.service;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Modifier;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : UserRegistrationEventPublisherTest
 * Description : Verifies UserRegistrationEventPublisher service contract methods.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class UserRegistrationEventPublisherTest {
    // Is an interface.
    @Test void shouldBeInterface() { assertTrue(UserRegistrationEventPublisher.class.isInterface()); }
    /* Is public. */
    @Test void shouldBePublic() { assertTrue(Modifier.isPublic(UserRegistrationEventPublisher.class.getModifiers())); }
    // Declares expected method count (at least).
    @Test void shouldDeclareMethods() { assertTrue(UserRegistrationEventPublisher.class.getDeclaredMethods().length >= 1); }
    /* Declares publish. */
    @Test void shouldDeclarePublish() { boolean found=java.util.Arrays.stream(UserRegistrationEventPublisher.class.getDeclaredMethods()).anyMatch(x->x.getName().equals("publish") && x.getParameterCount()==1); assertTrue(found); }
    /* Package check. */
    @Test void shouldBeInServicePackage() { assertTrue(UserRegistrationEventPublisher.class.getPackageName().startsWith("com.fundoo.notes.service")); }
    // Simple name check.
    @Test void shouldHaveExpectedName() { assertEquals("UserRegistrationEventPublisher", UserRegistrationEventPublisher.class.getSimpleName()); } // inline
}
