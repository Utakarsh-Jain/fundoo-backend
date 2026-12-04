package com.fundoo.notes.service;

import java.time.Duration;

/*
 * Interface Name : AuthTokenStore
 * Description    : Defines storage operations for verification, reset, and denied JWT tokens.
 * Author         : Utakarsh Jain
 * Date           : 04/12/2026
 */

public interface AuthTokenStore {

    // Stores an email verification token.
    void saveVerificationToken(String email, String token);

    // Consumes and removes a verification token, returning the associated email.
    String consumeVerificationToken(String token);

    // Stores a password reset token.
    void savePasswordResetToken(String email, String token);

    // Consumes and removes a password reset token, returning the associated email.
    String consumePasswordResetToken(String token);

    // Adds a JWT to the denylist for the given duration.
    void denyJwt(String token, Duration duration);

    // Checks whether a JWT has been denied.
    boolean isJwtDenied(String token);
}
