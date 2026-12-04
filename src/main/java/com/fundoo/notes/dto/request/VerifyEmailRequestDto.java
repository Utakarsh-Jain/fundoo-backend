package com.fundoo.notes.dto.request;

import jakarta.validation.constraints.NotBlank;

/*
 * Class Name  : VerifyEmailRequestDto
 * Description : Validates email verification token payloads.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

public class VerifyEmailRequestDto {

    @NotBlank(message = "Verification token is required")
    private String token;

    // Default constructor.
    public VerifyEmailRequestDto() {
    }

    // Returns the verification token.
    public String getToken() {
        return token;
    }

    // Sets the verification token.
    public void setToken(String token) {
        this.token = token;
    }
}
