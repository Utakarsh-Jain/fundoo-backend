package com.fundoo.notes.aspect;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
/*
 * Class Name  : LoggingAspectTest
 * Description : Verifies LoggingAspect logs before and after service methods.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class LoggingAspectTest {
    // Logs before method without throwing.
    @Test void shouldLogBeforeMethod() { LoggingAspect aspect=new LoggingAspect(); JoinPoint jp=mock(JoinPoint.class); Signature sig=mock(Signature.class); when(jp.getSignature()).thenReturn(sig); when(sig.toShortString()).thenReturn("UserService.login(..)"); assertDoesNotThrow(() -> aspect.logBeforeMethod(jp)); }
    /* Logs after method without throwing. */
    @Test void shouldLogAfterMethod() { LoggingAspect aspect=new LoggingAspect(); JoinPoint jp=mock(JoinPoint.class); Signature sig=mock(Signature.class); when(jp.getSignature()).thenReturn(sig); when(sig.toShortString()).thenReturn("UserService.login(..)"); assertDoesNotThrow(() -> aspect.logAfterMethod(jp)); }
    // Can be instantiated.
    @Test void shouldCreateAspect() { assertNotNull(new LoggingAspect()); }
    /* Uses join point signature. */
    @Test void shouldReadSignatureBefore() { LoggingAspect aspect=new LoggingAspect(); JoinPoint jp=mock(JoinPoint.class); Signature sig=mock(Signature.class); when(jp.getSignature()).thenReturn(sig); when(sig.toShortString()).thenReturn("X.y()"); aspect.logBeforeMethod(jp); verify(jp).getSignature(); }
    // Uses join point signature after.
    @Test void shouldReadSignatureAfter() { LoggingAspect aspect=new LoggingAspect(); JoinPoint jp=mock(JoinPoint.class); Signature sig=mock(Signature.class); when(jp.getSignature()).thenReturn(sig); when(sig.toShortString()).thenReturn("X.y()"); aspect.logAfterMethod(jp); verify(jp).getSignature(); } // inline
}
