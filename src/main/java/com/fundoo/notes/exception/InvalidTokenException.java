package com.fundoo.notes.exception;

/*
 * Class Name  : InvalidTokenException
 * Description : Thrown when an authentication, verification, or reset token is invalid.
 * Author      : Utakarsh Jain
 * Date        : 04/12/2026
 */

public class InvalidTokenException extends RuntimeException {

    // Creates an exception with a descriptive message.
    public InvalidTokenException(String message) {
        super(message);
    }
}
