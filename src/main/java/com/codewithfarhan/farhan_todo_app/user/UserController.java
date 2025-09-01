package com.codewithfarhan.farhan_todo_app.user;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@AllArgsConstructor
@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserDto> registerUser(
            @Valid @RequestBody UserRegistrationRequest request, UriComponentsBuilder uriBuilder
    ) {
        var userDto = userService.registerUser(request);

        var uri = uriBuilder.path("/user/{id}").buildAndExpand(userDto.getId()).toUri();

        return ResponseEntity.created(uri).body(userDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserRequest request
    ) {
        if (request.getFullName() == null && request.getEmail() == null) {
            throw new IllegalArgumentException("Either full name or email is required");
        }

        return ResponseEntity.ok(userService.updateUser(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(
            @PathVariable Long id, @Valid @RequestBody PasswordDto request
    ) {
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new IllegalArgumentException("Passwords and confirm password do not match");
        }

        userService.deleteUser(id, request);
        return ResponseEntity.noContent().build();
    }
}
