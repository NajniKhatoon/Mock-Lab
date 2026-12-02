package com.westminster.sports.exception;

import java.time.LocalDateTime;

/** PROVIDED — do not edit. The JSON body of every error response. */
public class ErrorResponse {

    private String message;
    private int status;
    private LocalDateTime timestamp;

    public ErrorResponse(String message, int status) {
        this.message   = message;
        this.status    = status;
        this.timestamp = LocalDateTime.now();
    }

    public String getMessage()          { return message; }
    public int getStatus()              { return status; }
    public LocalDateTime getTimestamp() { return timestamp; }
}
