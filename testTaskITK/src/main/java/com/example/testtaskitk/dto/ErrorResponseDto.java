package com.example.testtaskitk.dto;

public class ErrorResponseDto {
    private String error;
    private String message;
    private Integer status;
    private String stacktrace;



    public ErrorResponseDto(String error, String message, Integer status, String stacktrace) {
        this.error = error;
        this.message = message;
        this.status = status;
        this.stacktrace = stacktrace;
    }

    public ErrorResponseDto() {
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getStacktrace() {
        return stacktrace;
    }

    public void setStacktrace(String stacktrace) {
        this.stacktrace = stacktrace;
    }
}
