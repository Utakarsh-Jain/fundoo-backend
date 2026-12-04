package com.fundoo.notes.controller;

/*
 * Class Name  : ExcelImportControllerTest
 * Description : Tests ExcelImportController behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import com.fundoo.notes.entity.User;
import com.fundoo.notes.repository.UserRepository;
import com.fundoo.notes.service.TokenService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.job.JobInstance;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class ExcelImportControllerTest {

    @Mock
    private JobLauncher jobLauncher;

    @Mock
    private Job excelNoteImportJob;

    @Mock
    private TokenService tokenService;

    @Mock
    private UserRepository userRepository;

    private ExcelImportController controller;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        controller = new ExcelImportController(
                jobLauncher,
                excelNoteImportJob,
                tokenService,
                userRepository
        );
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    // Verifies rejects invalid authorization header.
    @Test
    void rejectsInvalidAuthorizationHeader() throws Exception {
        MockMultipartFile file = new MockMultipartFile(
                "file",
                "notes.xlsx",
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                "data".getBytes()
        );

        mockMvc.perform(multipart("/api/batch/import/notes")
                        .file(file)
                        .header("Authorization", "InvalidToken"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.message").value("Invalid authorization header"));
    }

    // Verifies rejects invalid jwt token.
    @Test
    void rejectsInvalidJwtToken() throws Exception {
        MockMultipartFile file = new MockMultipartFile(
                "file",
                "notes.xlsx",
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                "data".getBytes()
        );

        when(tokenService.isTokenValid("bad-token")).thenReturn(false);

        mockMvc.perform(multipart("/api/batch/import/notes")
                        .file(file)
                        .header("Authorization", "Bearer bad-token"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.message").value("Invalid or expired token"));
    }

    // Verifies rejects empty excel file.
    @Test
    void rejectsEmptyExcelFile() throws Exception {
        User user = new User("Utkarsh", "user@example.com", "secret");
        user.setId(1L);

        when(tokenService.isTokenValid("valid-token")).thenReturn(true);
        when(tokenService.extractSubject("valid-token")).thenReturn("user@example.com");
        when(userRepository.findByEmail("user@example.com")).thenReturn(Optional.of(user));

        MockMultipartFile emptyFile = new MockMultipartFile(
                "file",
                "notes.xlsx",
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                new byte[0]
        );

        mockMvc.perform(multipart("/api/batch/import/notes")
                        .file(emptyFile)
                        .header("Authorization", "Bearer valid-token"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Please upload an Excel file"));
    }

    // Verifies rejects non xlsx file.
    @Test
    void rejectsNonXlsxFile() throws Exception {
        User user = new User("Utkarsh", "user@example.com", "secret");
        user.setId(1L);

        when(tokenService.isTokenValid("valid-token")).thenReturn(true);
        when(tokenService.extractSubject("valid-token")).thenReturn("user@example.com");
        when(userRepository.findByEmail("user@example.com")).thenReturn(Optional.of(user));

        MockMultipartFile csvFile = new MockMultipartFile(
                "file",
                "notes.csv",
                "text/csv",
                "title,desc".getBytes()
        );

        mockMvc.perform(multipart("/api/batch/import/notes")
                        .file(csvFile)
                        .header("Authorization", "Bearer valid-token"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Only .xlsx files are supported"));
    }

    // Verifies throws when authenticated user not found.
    @Test
    void throwsWhenAuthenticatedUserNotFound() {
        MockMultipartFile file = new MockMultipartFile(
                "file",
                "notes.xlsx",
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                "data".getBytes()
        );

        when(tokenService.isTokenValid("valid-token")).thenReturn(true);
        when(tokenService.extractSubject("valid-token")).thenReturn("missing@example.com");
        when(userRepository.findByEmail("missing@example.com")).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                () -> controller.importNotes("Bearer valid-token", file));
    }

    // Verifies imports excel notes successfully.
    @Test
    void importsExcelNotesSuccessfully() throws Exception {
        User user = new User("Utkarsh", "user@example.com", "secret");
        user.setId(7L);

        JobInstance instance = new JobInstance(10L, "excelNoteImportJob");
        JobExecution execution = new JobExecution(99L, instance, new JobParameters());
        execution.setStatus(BatchStatus.COMPLETED);

        when(tokenService.isTokenValid("valid-token")).thenReturn(true);
        when(tokenService.extractSubject("valid-token")).thenReturn("user@example.com");
        when(userRepository.findByEmail("user@example.com")).thenReturn(Optional.of(user));
        when(jobLauncher.run(eq(excelNoteImportJob), any(JobParameters.class)))
                .thenReturn(execution);

        MockMultipartFile xlsxFile = new MockMultipartFile(
                "file",
                "notes.xlsx",
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                "fake-xlsx-content".getBytes()
        );

        mockMvc.perform(multipart("/api/batch/import/notes")
                        .file(xlsxFile)
                        .header("Authorization", "Bearer valid-token"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Excel import job executed"))
                .andExpect(jsonPath("$.jobName").value("excelNoteImportJob"))
                .andExpect(jsonPath("$.executionId").value(99))
                .andExpect(jsonPath("$.status").value("COMPLETED"));

        verify(jobLauncher).run(eq(excelNoteImportJob), any(JobParameters.class));
    }
}

