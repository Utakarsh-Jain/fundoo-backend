package com.fundoo.notes.service.impl;

/*
 * Class Name  : SmtpEmailServiceTest
 * Description : Tests SmtpEmailService behavior and contracts.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class SmtpEmailServiceTest {

    @Mock
    private JavaMailSender mailSender;

    private SmtpEmailService emailService;

    @BeforeEach
    void setUp() {
        emailService = new SmtpEmailService(
                mailSender,
                "noreply@example.com",
                "http://localhost:5173"
        );
    }

    // Verifies sends verification link.
    @Test
    void sendsVerificationLink() {
        emailService.sendVerificationEmail("user@example.com", "verify-token");

        ArgumentCaptor<SimpleMailMessage> captor =
                ArgumentCaptor.forClass(SimpleMailMessage.class);
        verify(mailSender).send(captor.capture());

        SimpleMailMessage message = captor.getValue();
        assertTrue(message.getSubject().contains("Verify"));
        assertTrue(message.getText().contains(
                "http://localhost:5173/verify-email?token=verify-token"
        ));
    }

    // Verifies sends password reset link.
    @Test
    void sendsPasswordResetLink() {
        emailService.sendPasswordResetEmail("user@example.com", "reset-token");

        ArgumentCaptor<SimpleMailMessage> captor =
                ArgumentCaptor.forClass(SimpleMailMessage.class);
        verify(mailSender).send(captor.capture());

        SimpleMailMessage message = captor.getValue();
        assertTrue(message.getSubject().contains("Reset"));
        assertTrue(message.getText().contains(
                "http://localhost:5173/reset-password?token=reset-token"
        ));
    }

    // Verifies skips sending when mail username is blank.
    @Test
    void skipsSendingWhenMailUsernameIsBlank() {
        SmtpEmailService service = new SmtpEmailService(
                mailSender,
                "",
                "http://localhost:5173"
        );

        service.sendVerificationEmail("user@example.com", "token");

        verify(mailSender, never()).send(
                org.mockito.ArgumentMatchers.any(SimpleMailMessage.class)
        );
    }

    // Verifies skips sending password reset when mail username is blank.
    @Test
    void skipsSendingPasswordResetWhenMailUsernameIsBlank() {
        SmtpEmailService service = new SmtpEmailService(
                mailSender,
                "   ",
                "http://localhost:5173"
        );

        service.sendPasswordResetEmail("user@example.com", "token");

        verify(mailSender, never()).send(
                org.mockito.ArgumentMatchers.any(SimpleMailMessage.class)
        );
    }

    // Verifies sets recipient and sender on verification email.
    @Test
    void setsRecipientAndSenderOnVerificationEmail() {
        emailService.sendVerificationEmail("recipient@example.com", "verify-123");

        ArgumentCaptor<SimpleMailMessage> captor = ArgumentCaptor.forClass(SimpleMailMessage.class);
        verify(mailSender).send(captor.capture());

        SimpleMailMessage message = captor.getValue();
        assertTrue(message.getTo() != null && message.getTo().length == 1);
        assertTrue("recipient@example.com".equals(message.getTo()[0]));
        assertTrue("noreply@example.com".equals(message.getFrom()));
    }
}

