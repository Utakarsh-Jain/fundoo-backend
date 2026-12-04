package com.fundoo.notes.aspect;

/*
 * Class Name  : PerformanceAspectTest
 * Description : Tests PerformanceAspect behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PerformanceAspectTest {

    @Mock
    private ProceedingJoinPoint joinPoint;

    @Mock
    private Signature signature;

    // Verifies returns proceed result and logs execution time.
    @Test
    void returnsProceedResultAndLogsExecutionTime() throws Throwable {
        PerformanceAspect aspect = new PerformanceAspect();
        when(joinPoint.getSignature()).thenReturn(signature);
        when(signature.toShortString()).thenReturn("NoteServiceImpl.getAllNotes(..)");
        when(joinPoint.proceed()).thenReturn("ok");

        Object result = aspect.measureExecutionTime(joinPoint);

        assertEquals("ok", result);
        verify(joinPoint).proceed();
        verify(signature).toShortString();
    }

    // Verifies propagates exception while logging execution time.
    @Test
    void propagatesExceptionWhileLoggingExecutionTime() throws Throwable {
        PerformanceAspect aspect = new PerformanceAspect();
        when(joinPoint.getSignature()).thenReturn(signature);
        when(signature.toShortString()).thenReturn("NoteServiceImpl.getAllNotes(..)");
        when(joinPoint.proceed()).thenThrow(new IllegalStateException("failure"));

        assertThrows(IllegalStateException.class, () -> aspect.measureExecutionTime(joinPoint));
        verify(signature).toShortString();
    }

    // Verifies handles null return value from proceed.
    @Test
    void handlesNullReturnValueFromProceed() throws Throwable {
        PerformanceAspect aspect = new PerformanceAspect();
        when(joinPoint.getSignature()).thenReturn(signature);
        when(signature.toShortString()).thenReturn("NoteServiceImpl.permanentlyDeleteNote(..)");
        when(joinPoint.proceed()).thenReturn(null);

        assertNull(aspect.measureExecutionTime(joinPoint));
    }

    // Verifies has aspect and component annotations.
    @Test
    void hasAspectAndComponentAnnotations() {
        assertTrue(PerformanceAspect.class.isAnnotationPresent(Aspect.class));
        assertTrue(PerformanceAspect.class.isAnnotationPresent(Component.class));
    }

    // Verifies declares around pointcut on service package.
    @Test
    void declaresAroundPointcutOnServicePackage() throws NoSuchMethodException {
        Method method = PerformanceAspect.class.getMethod("measureExecutionTime", ProceedingJoinPoint.class);
        assertEquals("execution(* com.fundoo.notes.service..*(..))", method.getAnnotation(Around.class).value());
    }
}

