package com.tomato.live.common.response;

import java.time.Instant;

public class ApiErrorResponse {

    private boolean success;
    private String message;
    private String errorCode;
    private Instant timestamp;
    private String path;

    public ApiErrorResponse(
            String message,
            String errorCode,
            String path
    ) {
        this.success = false;
        this.message = message;
        this.errorCode = errorCode;
        this.timestamp = Instant.now();
        this.path = path;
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
}
