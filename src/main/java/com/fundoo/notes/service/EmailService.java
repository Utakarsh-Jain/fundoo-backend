package com.fundoo.notes.service;

/*
 * Interface Name : EmailService
 * Description    : Defines transactional email sending operations for authentication.
 * Author         : Utakarsh Jain
 * Date           : 04/12/2026
 */

public interface EmailService {

    // Sends an email verification link to the user.
    void sendVerificationEmail(String email, String token);

    // Sends a password reset link to the user.
    void sendPasswordResetEmail(String email, String token);
}
