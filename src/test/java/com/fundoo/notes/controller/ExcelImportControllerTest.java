package com.fundoo.notes.controller;
import com.fundoo.notes.entity.User;
import com.fundoo.notes.repository.UserRepository;
import com.fundoo.notes.service.TokenService;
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
import org.springframework.mock.web.MockMultipartFile;
import java.util.Map;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
/*
 * Class Name  : ExcelImportControllerTest
 * Description : Verifies Excel import controller validation and job launch.
 * Author      : Utakarsh Jain
 * Date        : 16/11/2026
 */
@ExtendWith(MockitoExtension.class)
class ExcelImportControllerTest {
    @Mock private JobLauncher jobLauncher;
    @Mock private Job excelNoteImportJob;
    @Mock private TokenService tokenService;
    @Mock private UserRepository userRepository;

    private ExcelImportController controller() { return new ExcelImportController(jobLauncher, excelNoteImportJob, tokenService, userRepository); }

    // Rejects missing auth header.
    @Test void shouldRejectMissingAuthorization() throws Exception {
        ResponseEntity<Map<String,Object>> res = controller().importNotes(null, new MockMultipartFile("file","a.xlsx","application/vnd.ms-excel", new byte[]{1}));
        assertEquals(401, res.getStatusCode().value());
    }
    /* Rejects invalid token. */
    @Test void shouldRejectInvalidToken() throws Exception {
        when(tokenService.isTokenValid("bad")).thenReturn(false);
        ResponseEntity<Map<String,Object>> res = controller().importNotes("Bearer bad", new MockMultipartFile("file","a.xlsx","application/vnd.ms-excel", new byte[]{1}));
        assertEquals(401, res.getStatusCode().value());
    }
    // Rejects empty file.
    @Test void shouldRejectEmptyFile() throws Exception {
        when(tokenService.isTokenValid("t")).thenReturn(true);
        when(tokenService.extractSubject("t")).thenReturn("u@e.com");
        User u=new User(); u.setId(1L); when(userRepository.findByEmail("u@e.com")).thenReturn(Optional.of(u));
        ResponseEntity<Map<String,Object>> res = controller().importNotes("Bearer t", new MockMultipartFile("file","a.xlsx","application/vnd.ms-excel", new byte[]{}));
        assertEquals(400, res.getStatusCode().value());
    }
    /* Rejects non-xlsx file. */
    @Test void shouldRejectNonXlsxFile() throws Exception {
        when(tokenService.isTokenValid("t")).thenReturn(true);
        when(tokenService.extractSubject("t")).thenReturn("u@e.com");
        User u=new User(); u.setId(1L); when(userRepository.findByEmail("u@e.com")).thenReturn(Optional.of(u));
        ResponseEntity<Map<String,Object>> res = controller().importNotes("Bearer t", new MockMultipartFile("file","a.txt","text/plain", new byte[]{1}));
        assertEquals(400, res.getStatusCode().value());
    }
    // Launches job for valid xlsx.
    @Test void shouldLaunchJobForValidXlsx() throws Exception {
        when(tokenService.isTokenValid("t")).thenReturn(true);
        when(tokenService.extractSubject("t")).thenReturn("u@e.com");
        User u=new User(); u.setId(1L); when(userRepository.findByEmail("u@e.com")).thenReturn(Optional.of(u));
        JobExecution exec = mock(JobExecution.class); JobInstance instance = mock(JobInstance.class);
        when(instance.getJobName()).thenReturn("excelNoteImportJob"); when(exec.getJobInstance()).thenReturn(instance);
        when(exec.getId()).thenReturn(5L); when(exec.getStatus()).thenReturn(BatchStatus.COMPLETED);
        when(jobLauncher.run(eq(excelNoteImportJob), any(JobParameters.class))).thenReturn(exec);
        ResponseEntity<Map<String,Object>> res = controller().importNotes("Bearer t", new MockMultipartFile("file","notes.xlsx","application/vnd.ms-excel", new byte[]{1,2,3}));
        assertEquals(200, res.getStatusCode().value());
        assertEquals("COMPLETED", res.getBody().get("status")); // inline: status
    }
}
