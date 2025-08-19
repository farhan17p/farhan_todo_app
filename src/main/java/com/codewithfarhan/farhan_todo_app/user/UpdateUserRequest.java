package com.codewithfarhan.farhan_todo_app.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateUserRequest {
    @Size(min = 1, max = 100, message = "Full name must be between 1 and 100 characters")
    private String fullName;

    @Size(min = 1, message = "Email can not be empty")
    @Email(message = "Email should be valid")
    private String email;
}
