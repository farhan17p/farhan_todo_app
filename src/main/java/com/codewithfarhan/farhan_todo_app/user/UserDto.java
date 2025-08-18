package com.codewithfarhan.farhan_todo_app.user;

import com.codewithfarhan.farhan_todo_app.todo.Todo;
import lombok.Data;

import java.util.List;

@Data
public class UserDto {
    private Long id;
    private String fullName;
    private String email;
    private String createdAt;
    private String lastLogin;
    private List<Todo> todos;
}
