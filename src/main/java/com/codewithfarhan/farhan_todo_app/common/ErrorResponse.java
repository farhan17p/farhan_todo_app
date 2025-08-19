package com.codewithfarhan.farhan_todo_app.common;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@AllArgsConstructor
@Data
public class ErrorResponse {
    private List<String> message;
    private int status;
}
