package com.fundoo.notes.event;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/*
 * Class Name  : UserRegistrationEventTest
 * Description : Verifies UserRegistrationEvent record stores event data.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class UserRegistrationEventTest {
    // Stores constructor values.
    @Test void shouldStoreValues() { UserRegistrationEvent e=new UserRegistrationEvent(1L,"U","u@e.com"); assertEquals(1L,e.userId()); assertEquals("U",e.firstName()); assertEquals("u@e.com",e.email()); }
    /* Equality for same values. */
    @Test void shouldMatchEqualEvents() { UserRegistrationEvent a=new UserRegistrationEvent(1L,"U","u@e.com"); UserRegistrationEvent b=new UserRegistrationEvent(1L,"U","u@e.com"); assertEquals(a,b); assertEquals(a.hashCode(), b.hashCode()); }
    // Inequality for different values.
    @Test void shouldNotMatchDifferentEvents() { assertNotEquals(new UserRegistrationEvent(1L,"U","u@e.com"), new UserRegistrationEvent(2L,"U","u@e.com")); }
    /* Allows null values. */
    @Test void shouldAllowNullValues() { UserRegistrationEvent e=new UserRegistrationEvent(null,null,null); assertNull(e.userId()); assertNull(e.firstName()); }
    // toString contains field info.
    @Test void shouldExposeToString() { String s=new UserRegistrationEvent(1L,"U","u@e.com").toString(); assertTrue(s.contains("u@e.com")); } // inline
}
