package com.fundoo.notes.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/*
 * Class Name  : EmailRequestDto
 * Description : Validates email address payloads for verification
 *               and password reset requests.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

public class EmailRequestDto {

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email")
    private String email;

    // Default constructor.
    public EmailRequestDto() {
    }

    // Returns the email address.
    public String getEmail() {
        return email;
    }

    // Sets the email address.
    public void setEmail(String email) {
        this.email = email;
    }
}
