package com.fundoo.notes.config;

/*
 * Class Name  : ExcelNoteImportConfigTest
 * Description : Tests ExcelNoteImportConfig behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fundoo.notes.dto.request.NoteExcelRow;
import com.fundoo.notes.entity.Note;
import com.fundoo.notes.entity.User;
import com.fundoo.notes.repository.NoteRepository;
import com.fundoo.notes.repository.UserRepository;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.batch.infrastructure.item.ItemReader;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.transaction.PlatformTransactionManager;

import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ExcelNoteImportConfigTest {

    private final ExcelNoteImportConfig config = new ExcelNoteImportConfig();

    // Verifies reads rows from excel and skips header and blank rows.
    @Test
    void readsRowsFromExcelAndSkipsHeaderAndBlankRows(@TempDir Path tempDir) throws Exception {
        Path excelPath = tempDir.resolve("notes.xlsx");
        try (XSSFWorkbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Notes");
            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("Title");
            header.createCell(1).setCellValue("Description");

            Row empty = sheet.createRow(1);
            empty.createCell(0).setCellValue("   ");
            empty.createCell(1).setCellValue("   ");

            Row data = sheet.createRow(2);
            data.createCell(0).setCellValue("Note 1");
            data.createCell(1).setCellValue("Desc 1");

            try (OutputStream out = Files.newOutputStream(excelPath)) {
                workbook.write(out);
            }
        }

        ItemReader<NoteExcelRow> reader = config.excelNoteReader(excelPath.toString());
        NoteExcelRow first = reader.read();
        NoteExcelRow second = reader.read();

        assertNotNull(first);
        assertEquals("Note 1", first.title());
        assertEquals("Desc 1", first.description());
        assertNull(second);
    }

    // Verifies processes valid and invalid rows.
    @Test
    void processesValidAndInvalidRows() throws Exception {
        UserRepository userRepository = mock(UserRepository.class);
        User user = new User("Utkarsh", "user@example.com", "secret");
        user.setId(1L);
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        ItemProcessor<NoteExcelRow, Note> processor = config.excelNoteProcessor(userRepository, 1L);

        assertNull(processor.process(new NoteExcelRow("  ", "desc")));
        assertNull(processor.process(new NoteExcelRow("a".repeat(256), "desc")));

        Note note = processor.process(new NoteExcelRow("  Valid Title  ", "Body"));
        assertNotNull(note);
        assertEquals("Valid Title", note.getTitle());
        assertEquals("Body", note.getDescription());
        assertEquals(user, note.getUser());
    }

    // Verifies throws when user is missing during processing.
    @Test
    void throwsWhenUserIsMissingDuringProcessing() {
        UserRepository userRepository = mock(UserRepository.class);
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        ItemProcessor<NoteExcelRow, Note> processor = config.excelNoteProcessor(userRepository, 99L);

        assertThrows(IllegalArgumentException.class,
                () -> processor.process(new NoteExcelRow("Title", "Body")));
    }

    // Verifies writes notes and builds batch step and job.
    @Test
    void writesNotesAndBuildsBatchStepAndJob() throws Exception {
        NoteRepository noteRepository = mock(NoteRepository.class);
        ItemWriter<Note> writer = config.excelNoteWriter(noteRepository);
        List<Note> items = List.of(new Note("Title", "Desc", new User()));

        writer.write(new Chunk<>(items));
        verify(noteRepository).saveAll(items);

        JobRepository jobRepository = mock(JobRepository.class);
        PlatformTransactionManager txManager = mock(PlatformTransactionManager.class);
        ItemReader<NoteExcelRow> reader = () -> null;
        ItemProcessor<NoteExcelRow, Note> processor = row -> null;

        Step step = config.excelNoteImportStep(jobRepository, txManager, reader, processor, writer);
        Job job = config.excelNoteImportJob(jobRepository, step);

        assertEquals("excelNoteImportStep", step.getName());
        assertEquals("excelNoteImportJob", job.getName());
    }

    // Verifies throws when excel file does not exist.
    @Test
    void throwsWhenExcelFileDoesNotExist(@TempDir Path tempDir) {
        Path missing = tempDir.resolve("missing.xlsx");
        assertThrows(Exception.class, () -> config.excelNoteReader(missing.toString()));
    }
}

