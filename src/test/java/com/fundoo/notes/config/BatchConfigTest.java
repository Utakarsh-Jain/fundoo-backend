package com.fundoo.notes.config;

/*
 * Class Name  : BatchConfigTest
 * Description : Tests BatchConfig behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.Test;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.batch.infrastructure.item.ItemReader;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

class BatchConfigTest {

    private final BatchConfig config = new BatchConfig();

    // Verifies reads and processes and writes batch items.
    @Test
    void readsAndProcessesAndWritesBatchItems() throws Exception {
        ItemReader<String> reader = config.itemReader();
        ItemProcessor<String, String> processor = config.itemProcessor();
        ItemWriter<String> writer = config.itemWriter();

        List<String> processed = new ArrayList<>();
        String item;
        while ((item = reader.read()) != null) {
            processed.add(processor.process(item));
        }

        assertEquals(
                List.of("FUNDOO NOTES", "SPRING BOOT", "SPRING BATCH", "REDIS CACHE", "RABBITMQ MESSAGING"),
                processed
        );

        writer.write(new Chunk<>(processed));
    }

    // Verifies builds step and job beans.
    @Test
    void buildsStepAndJobBeans() {
        JobRepository jobRepository = mock(JobRepository.class);
        PlatformTransactionManager txManager = mock(PlatformTransactionManager.class);

        Step step = config.noteProcessingStep(
                jobRepository,
                txManager,
                config.itemReader(),
                config.itemProcessor(),
                config.itemWriter()
        );
        Job job = config.noteProcessingJob(jobRepository, step);

        assertNotNull(step);
        assertEquals("noteProcessingStep", step.getName());
        assertNotNull(job);
        assertEquals("noteProcessingJob", job.getName());
    }

    // Verifies item reader returns null after exhausting items.
    @Test
    void itemReaderReturnsNullAfterExhaustingItems() throws Exception {
        ItemReader<String> reader = config.itemReader();
        for (int i = 0; i < 5; i++) {
            assertNotNull(reader.read());
        }
        assertNull(reader.read());
    }

    // Verifies item writer handles empty chunk without error.
    @Test
    void itemWriterHandlesEmptyChunkWithoutError() {
        ItemWriter<String> writer = config.itemWriter();
        assertDoesNotThrow(() -> writer.write(new Chunk<>(List.of())));
    }

    // Verifies has configuration annotation.
    @Test
    void hasConfigurationAnnotation() {
        assertTrue(BatchConfig.class.isAnnotationPresent(Configuration.class));
    }
}

