package com.example.demo.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ErrorResponse {
    @JsonProperty
    private String status = "error";
    @JsonProperty
    private String message;

    public ErrorResponse(String message) {
        this.message = message;
    }

    public String getStatus() { return status; }
    public String getMessage() { return message; }
}
