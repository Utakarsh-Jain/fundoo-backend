package com.fundoo.notes.aspect;

/*
 * Class Name  : LoggingAspectTest
 * Description : Tests LoggingAspect behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LoggingAspectTest {

    @Mock
    private JoinPoint joinPoint;

    @Mock
    private Signature signature;

    // Verifies logs before and after service method execution.
    @Test
    void logsBeforeAndAfterServiceMethodExecution() {
        LoggingAspect aspect = new LoggingAspect();
        when(joinPoint.getSignature()).thenReturn(signature);
        when(signature.toShortString()).thenReturn("NoteServiceImpl.createNote(..)");

        aspect.logBeforeMethod(joinPoint);
        aspect.logAfterMethod(joinPoint);

        verify(signature, times(2)).toShortString();
    }

    // Verifies logs before method without throwing.
    @Test
    void logsBeforeMethodWithoutThrowing() {
        LoggingAspect aspect = new LoggingAspect();
        when(joinPoint.getSignature()).thenReturn(signature);
        when(signature.toShortString()).thenReturn("UserServiceImpl.login(..)");

        assertDoesNotThrow(() -> aspect.logBeforeMethod(joinPoint));
    }

    // Verifies logs after method without throwing.
    @Test
    void logsAfterMethodWithoutThrowing() {
        LoggingAspect aspect = new LoggingAspect();
        when(joinPoint.getSignature()).thenReturn(signature);
        when(signature.toShortString()).thenReturn("UserServiceImpl.register(..)");

        assertDoesNotThrow(() -> aspect.logAfterMethod(joinPoint));
    }

    // Verifies has aspect and component annotations.
    @Test
    void hasAspectAndComponentAnnotations() {
        assertTrue(LoggingAspect.class.isAnnotationPresent(Aspect.class));
        assertTrue(LoggingAspect.class.isAnnotationPresent(Component.class));
    }

    // Verifies declares before and after pointcuts on service package.
    @Test
    void declaresBeforeAndAfterPointcutsOnServicePackage() throws NoSuchMethodException {
        Method before = LoggingAspect.class.getMethod("logBeforeMethod", JoinPoint.class);
        Method after = LoggingAspect.class.getMethod("logAfterMethod", JoinPoint.class);

        assertEquals("execution(* com.fundoo.notes.service..*(..))", before.getAnnotation(Before.class).value());
        assertEquals("execution(* com.fundoo.notes.service..*(..))", after.getAnnotation(After.class).value());
    }
}

