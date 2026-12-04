
package com.fundoo.notes.controller;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/*
 * Class Name  : BatchJobController
 * Description : Exposes endpoint to trigger the Spring Batch
 *               note processing job.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

@RestController
@RequestMapping("/api/batch")
public class BatchJobController {

    private final JobLauncher jobLauncher;
    private final Job noteProcessingJob;

    // Constructor injection of JobLauncher and noteProcessingJob.
    public BatchJobController(
            JobLauncher jobLauncher,
            Job noteProcessingJob) {
        this.jobLauncher = jobLauncher;
        this.noteProcessingJob = noteProcessingJob;
    }

    // Launches the note processing batch job and returns execution details.
    @PostMapping("/run")
    public ResponseEntity<Map<String, Object>> runBatchJob()
            throws Exception {

        JobExecution execution = jobLauncher.run(
                noteProcessingJob,
                new JobParametersBuilder()
                        .addLong("run.id", System.currentTimeMillis())
                        .toJobParameters()
        );

        return ResponseEntity.ok(Map.of(
                "jobName", execution.getJobInstance().getJobName(),
                "executionId", execution.getId(),
                "status", execution.getStatus().toString()
        ));
    }
}
