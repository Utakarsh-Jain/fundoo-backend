package com.fundoo.notes.controller;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.job.JobInstance;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.BatchStatus;
import org.springframework.http.ResponseEntity;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
/*
 * Class Name  : BatchJobControllerTest
 * Description : Verifies BatchJobController launches the batch job and returns status.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
@ExtendWith(MockitoExtension.class)
class BatchJobControllerTest {
    @Mock private JobLauncher jobLauncher; // mock launcher
    @Mock private Job noteProcessingJob;

    // Runs job and returns OK response.
    @Test void shouldRunBatchJob() throws Exception {
        JobExecution exec = mock(JobExecution.class);
        JobInstance instance = mock(JobInstance.class);
        when(instance.getJobName()).thenReturn("noteProcessingJob");
        when(exec.getJobInstance()).thenReturn(instance);
        when(exec.getId()).thenReturn(10L);
        when(exec.getStatus()).thenReturn(BatchStatus.COMPLETED);
        when(jobLauncher.run(eq(noteProcessingJob), any(JobParameters.class))).thenReturn(exec);

        BatchJobController controller = new BatchJobController(jobLauncher, noteProcessingJob);
        ResponseEntity<Map<String,Object>> res = controller.runBatchJob();
        assertEquals(200, res.getStatusCode().value());
        assertEquals("COMPLETED", res.getBody().get("status"));
    }
    /* Returns job name in response. */
    @Test void shouldReturnJobName() throws Exception {
        JobExecution exec = mock(JobExecution.class); JobInstance instance = mock(JobInstance.class);
        when(instance.getJobName()).thenReturn("noteProcessingJob"); when(exec.getJobInstance()).thenReturn(instance);
        when(exec.getId()).thenReturn(1L); when(exec.getStatus()).thenReturn(BatchStatus.STARTED);
        when(jobLauncher.run(any(), any())).thenReturn(exec);
        ResponseEntity<Map<String,Object>> res = new BatchJobController(jobLauncher, noteProcessingJob).runBatchJob();
        assertEquals("noteProcessingJob", res.getBody().get("jobName"));
    }
    // Returns execution id.
    @Test void shouldReturnExecutionId() throws Exception {
        JobExecution exec = mock(JobExecution.class); JobInstance instance = mock(JobInstance.class);
        when(instance.getJobName()).thenReturn("job"); when(exec.getJobInstance()).thenReturn(instance);
        when(exec.getId()).thenReturn(99L); when(exec.getStatus()).thenReturn(BatchStatus.COMPLETED);
        when(jobLauncher.run(any(), any())).thenReturn(exec);
        ResponseEntity<Map<String,Object>> res = new BatchJobController(jobLauncher, noteProcessingJob).runBatchJob();
        assertEquals(99L, res.getBody().get("executionId"));
    }
    /* Invokes job launcher once. */
    @Test void shouldInvokeJobLauncher() throws Exception {
        JobExecution exec = mock(JobExecution.class); JobInstance instance = mock(JobInstance.class);
        when(instance.getJobName()).thenReturn("job"); when(exec.getJobInstance()).thenReturn(instance);
        when(exec.getId()).thenReturn(1L); when(exec.getStatus()).thenReturn(BatchStatus.COMPLETED);
        when(jobLauncher.run(any(), any())).thenReturn(exec);
        new BatchJobController(jobLauncher, noteProcessingJob).runBatchJob();
        verify(jobLauncher, times(1)).run(eq(noteProcessingJob), any(JobParameters.class));
    }
    // Controller can be constructed.
    @Test void shouldCreateController() { assertNotNull(new BatchJobController(jobLauncher, noteProcessingJob)); } // inline
}
