package com.devs_karebe.movies.shareds.response;

import java.time.LocalDateTime;

public class ErrorResponse {
    private int status;
    private String code;
    private String message;
    private Object details; // <- validações, campos, etc
    private LocalDateTime timestamp;
    private String path;

    public ErrorResponse(int status, String code, String message, Object details, String path, LocalDateTime timestamp) {
        this.status = status;
        this.code = code;
        this.message = message;
        this.details = details;
        this.path = path;
        this.timestamp = timestamp;
    }

    public ErrorResponse(int status, String code, String message, LocalDateTime timestamp) {
        this.status = status;
        this.code = code;
        this.message = message;
        this.timestamp = timestamp;
    }

    // Getters
    public int getStatus() { return status; }
    public String getCode() { return code; }
    public String getMessage() { return message; }
    public Object getDetails() { return details; }
    public String getPath() { return path; }
    public LocalDateTime getTimestamp() { return timestamp; }

    // Setters
    public void setStatus(int status) { this.status = status; }
    public void setCode(String code) { this.code = code; }
    public void setMessage(String message) { this.message = message; }
    public void setDetails(Object details) { this.details = details; }
    public void setPath(String path) { this.path = path; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}