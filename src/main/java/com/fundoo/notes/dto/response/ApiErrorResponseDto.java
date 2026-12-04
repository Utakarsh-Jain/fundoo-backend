/*
 * Class Name  : ApiErrorResponseDto
 * Description : Represents a standardized API error response
 *               containing timestamp, status, error, message,
 *               request path and validation errors.
 * Author      : Utakarsh Jain
 * Date        : 14/11/2026
 */

package com.fundoo.notes.dto.response;

import java.time.LocalDateTime;
import java.util.Map;

public class ApiErrorResponseDto {

    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
    private Map<String, String> validationErrors;

    // Initializes ApiErrorResponseDto dependencies.
    public ApiErrorResponseDto() {
    }

    // Initializes ApiErrorResponseDto dependencies.
    public ApiErrorResponseDto(
            LocalDateTime timestamp,
            int status,
            String error,
            String message,
            String path,
            Map<String, String> validationErrors) {

        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
        this.validationErrors = validationErrors;
    }

    // Returns the error timestamp.
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    // Handles set timestamp.
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    // Returns the HTTP status code.
    public int getStatus() {
        return status;
    }

    // Handles set status.
    public void setStatus(int status) {
        this.status = status;
    }

    // Returns the HTTP error description.
    public String getError() {
        return error;
    }

    // Handles set error.
    public void setError(String error) {
        this.error = error;
    }

    // Returns the detailed error message.
    public String getMessage() {
        return message;
    }

    // Handles set message.
    public void setMessage(String message) {
        this.message = message;
    }

    // Returns the requested API path.
    public String getPath() {
        return path;
    }

    // Handles set path.
    public void setPath(String path) {
        this.path = path;
    }

    // Returns field-level validation errors, if any.
    public Map<String, String> getValidationErrors() {
        return validationErrors;
    }

    // Handles set validation errors.
    public void setValidationErrors(Map<String, String> validationErrors) {
        this.validationErrors = validationErrors;
    }
}