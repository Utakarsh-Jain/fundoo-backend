package com.fundoo.notes.controller;

/*
 * Class Name  : BatchJobControllerTest
 * Description : Tests BatchJobController behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.job.JobInstance;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class BatchJobControllerTest {

    @Mock
    private JobLauncher jobLauncher;

    @Mock
    private Job noteProcessingJob;

    private BatchJobController controller;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        controller = new BatchJobController(jobLauncher, noteProcessingJob);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    // Verifies runs batch job successfully.
    @Test
    void runsBatchJobSuccessfully() throws Exception {
        JobInstance instance = new JobInstance(1L, "noteProcessingJob");
        JobExecution execution = new JobExecution(42L, instance, new JobParameters());
        execution.setStatus(BatchStatus.COMPLETED);

        when(jobLauncher.run(eq(noteProcessingJob), any(JobParameters.class)))
                .thenReturn(execution);

        mockMvc.perform(post("/api/batch/run"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.jobName").value("noteProcessingJob"))
                .andExpect(jsonPath("$.executionId").value(42))
                .andExpect(jsonPath("$.status").value("COMPLETED"));

        verify(jobLauncher).run(eq(noteProcessingJob), any(JobParameters.class));
    }

    // Verifies propagates exception when launcher fails.
    @Test
    void propagatesExceptionWhenLauncherFails() throws Exception {
        when(jobLauncher.run(eq(noteProcessingJob), any(JobParameters.class)))
                .thenThrow(new RuntimeException("Batch failure"));

        assertThrows(RuntimeException.class, () -> controller.runBatchJob());
    }

    // Verifies passes run id parameter to job launcher.
    @Test
    void passesRunIdParameterToJobLauncher() throws Exception {
        JobInstance instance = new JobInstance(2L, "noteProcessingJob");
        JobExecution execution = new JobExecution(55L, instance, new JobParameters());
        execution.setStatus(BatchStatus.COMPLETED);
        when(jobLauncher.run(eq(noteProcessingJob), any(JobParameters.class))).thenReturn(execution);

        controller.runBatchJob();

        ArgumentCaptor<JobParameters> captor = ArgumentCaptor.forClass(JobParameters.class);
        verify(jobLauncher).run(eq(noteProcessingJob), captor.capture());
        assertNotNull(captor.getValue().getLong("run.id"));
    }

    // Verifies returns failed status when execution fails.
    @Test
    void returnsFailedStatusWhenExecutionFails() throws Exception {
        JobInstance instance = new JobInstance(3L, "noteProcessingJob");
        JobExecution execution = new JobExecution(77L, instance, new JobParameters());
        execution.setStatus(BatchStatus.FAILED);
        when(jobLauncher.run(eq(noteProcessingJob), any(JobParameters.class))).thenReturn(execution);

        ResponseEntity<Map<String, Object>> response = controller.runBatchJob();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("FAILED", response.getBody().get("status"));
    }

    // Verifies returns started status when execution is started.
    @Test
    void returnsStartedStatusWhenExecutionIsStarted() throws Exception {
        JobInstance instance = new JobInstance(4L, "noteProcessingJob");
        JobExecution execution = new JobExecution(88L, instance, new JobParameters());
        execution.setStatus(BatchStatus.STARTED);
        when(jobLauncher.run(eq(noteProcessingJob), any(JobParameters.class))).thenReturn(execution);

        ResponseEntity<Map<String, Object>> response = controller.runBatchJob();

        assertEquals(88L, response.getBody().get("executionId"));
        assertEquals("STARTED", response.getBody().get("status"));
    }
}

