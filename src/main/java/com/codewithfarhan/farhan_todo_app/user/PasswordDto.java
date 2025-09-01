package com.codewithfarhan.farhan_todo_app.user;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PasswordDto {
    @NotBlank
    private String password;

    @NotBlank
    private String confirmPassword;
}
