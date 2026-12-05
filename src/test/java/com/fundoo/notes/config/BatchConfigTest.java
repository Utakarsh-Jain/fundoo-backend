package com.fundoo.notes.config;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Class Name  : BatchConfigTest
 * Description : Verifies basic Spring Batch bean definitions in BatchConfig.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
class BatchConfigTest {
    // Config can be instantiated.
    @Test void shouldCreateConfig() { assertNotNull(new BatchConfig()); }
    /* Reader bean should not be null. */
    @Test void shouldCreateItemReader() { assertNotNull(new BatchConfig().itemReader()); }
    // Processor bean should not be null.
    @Test void shouldCreateItemProcessor() { assertNotNull(new BatchConfig().itemProcessor()); }
    /* Writer bean should not be null. */
    @Test void shouldCreateItemWriter() { assertNotNull(new BatchConfig().itemWriter()); }
    // Processor should uppercase input.
    @Test void shouldUppercaseProcessedItem() throws Exception { assertEquals("HELLO", new BatchConfig().itemProcessor().process("hello")); } // inline: transform
}