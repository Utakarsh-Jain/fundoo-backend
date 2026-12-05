package com.fundoo.notes.aspect;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
/*
 * Class Name  : PerformanceAspectTest
 * Description : Verifies PerformanceAspect measures and proceeds join points.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class PerformanceAspectTest {
    // Proceeds and returns result.
    @Test void shouldProceedAndReturnResult() throws Throwable { PerformanceAspect aspect=new PerformanceAspect(); ProceedingJoinPoint pjp=mock(ProceedingJoinPoint.class); Signature sig=mock(Signature.class); when(pjp.getSignature()).thenReturn(sig); when(sig.toShortString()).thenReturn("Svc.m()"); when(pjp.proceed()).thenReturn("ok"); assertEquals("ok", aspect.measureExecutionTime(pjp)); }
    /* Calls proceed once. */
    @Test void shouldCallProceedOnce() throws Throwable { PerformanceAspect aspect=new PerformanceAspect(); ProceedingJoinPoint pjp=mock(ProceedingJoinPoint.class); Signature sig=mock(Signature.class); when(pjp.getSignature()).thenReturn(sig); when(sig.toShortString()).thenReturn("Svc.m()"); when(pjp.proceed()).thenReturn(null); aspect.measureExecutionTime(pjp); verify(pjp, times(1)).proceed(); }
    // Propagates exception.
    @Test void shouldPropagateException() throws Throwable { PerformanceAspect aspect=new PerformanceAspect(); ProceedingJoinPoint pjp=mock(ProceedingJoinPoint.class); Signature sig=mock(Signature.class); when(pjp.getSignature()).thenReturn(sig); when(sig.toShortString()).thenReturn("Svc.m()"); when(pjp.proceed()).thenThrow(new RuntimeException("boom")); assertThrows(RuntimeException.class, () -> aspect.measureExecutionTime(pjp)); }
    /* Can be instantiated. */
    @Test void shouldCreateAspect() { assertNotNull(new PerformanceAspect()); }
    // Reads signature for logging.
    @Test void shouldReadSignature() throws Throwable { PerformanceAspect aspect=new PerformanceAspect(); ProceedingJoinPoint pjp=mock(ProceedingJoinPoint.class); Signature sig=mock(Signature.class); when(pjp.getSignature()).thenReturn(sig); when(sig.toShortString()).thenReturn("Svc.m()"); when(pjp.proceed()).thenReturn(1); aspect.measureExecutionTime(pjp); verify(pjp).getSignature(); } // inline
}
