package com.codewithfarhan.farhan_todo_app.admin;

import com.codewithfarhan.farhan_todo_app.user.UserDto;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/admin")
public class AdminController {
    private final AdminService adminService ;

    @GetMapping("/user")
    public List<UserDto> getAllUsers(
            @RequestParam(required = false, name = "sort", defaultValue = "createdAt") String sortBy,
            @RequestParam(required = false, name = "direction", defaultValue = "asc") String direction
    ) {
        return adminService.getAllUsers(sortBy, direction);
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.getUserById(id));
    }
}
