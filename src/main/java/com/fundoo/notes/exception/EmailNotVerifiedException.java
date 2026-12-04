package com.fundoo.notes.exception;

/*
 * Class Name  : EmailNotVerifiedException
 * Description : Thrown when a user attempts to log in before verifying their email.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

public class EmailNotVerifiedException extends RuntimeException {

    // Creates an exception with a descriptive message.
    public EmailNotVerifiedException(String message) {
        super(message);
    }
}
