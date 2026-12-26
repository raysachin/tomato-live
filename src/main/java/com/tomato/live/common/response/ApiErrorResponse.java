package com.tomato.live.common.response;

import java.time.Instant;
import java.util.List;

public class ApiErrorResponse {

    private boolean success;
    private String message;
    private String errorCode;
    private Instant timestamp;
    private String path;
    private List<FieldError> fieldErrors;

    public ApiErrorResponse(
            String message,
            String errorCode,
            String path
    ) {
        this(message, errorCode, path, List.of());
    }

    public ApiErrorResponse(
            String message,
            String errorCode,
            String path,
            List<FieldError> fieldErrors
    ) {
        this.success = false;
        this.message = message;
        this.errorCode = errorCode;
        this.timestamp = Instant.now();
        this.path = path;
        this.fieldErrors = List.copyOf(fieldErrors);
    }

    // Getters

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getPath() {
        return path;
    }

    public List<FieldError> getFieldErrors() {
        return fieldErrors;
    }

    public record FieldError(String field, String message) {
    }
}
