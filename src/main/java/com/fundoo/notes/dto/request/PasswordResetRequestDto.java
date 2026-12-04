package com.fundoo.notes.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/*
 * Class Name  : PasswordResetRequestDto
 * Description : Validates password reset token and new password fields.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

public class PasswordResetRequestDto {

    @NotBlank(message = "Reset token is required")
    private String token;

    @NotBlank(message = "New password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String newPassword;

    // Default constructor.
    public PasswordResetRequestDto() {
    }

    // Returns the reset token.
    public String getToken() {
        return token;
    }

    // Sets the reset token.
    public void setToken(String token) {
        this.token = token;
    }

    // Returns the new password.
    public String getNewPassword() {
        return newPassword;
    }

    // Sets the new password.
    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }
}
