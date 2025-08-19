package com.codewithfarhan.farhan_todo_app.common;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@Data
public class ErrorResponse {
    private List<String> message;
    private int status;
    private LocalDateTime timestamp;

    public ErrorResponse(List<String> message, int status) {
        this.message = message;
        this.status = status;
        this.timestamp = LocalDateTime.now();
    }
}
