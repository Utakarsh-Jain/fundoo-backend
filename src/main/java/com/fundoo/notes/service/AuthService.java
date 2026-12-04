package com.fundoo.notes.service;

/*
 * Interface Name : AuthService
 * Description    : Defines email verification, password reset, and logout operations.
 * Author         : Utakarsh Jain
 * Date           : 04/12/2026
 */

public interface AuthService {

    // Generates and sends an email verification token.
    void sendVerificationEmail(String email);

    // Verifies a user's email using the supplied token.
    void verifyEmail(String token);

    // Initiates a password reset flow for the user's email.
    void requestPasswordReset(String email);

    // Updates the user's password using a valid reset token.
    void resetPassword(String token, String newPassword);

    // Invalidates the current JWT on logout.
    void logout(String authorizationHeader);
}
