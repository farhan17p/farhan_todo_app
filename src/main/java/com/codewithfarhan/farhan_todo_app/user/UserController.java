package com.codewithfarhan.farhan_todo_app.user;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@AllArgsConstructor
@RestController
@RequestMapping("/users")
public class UserController {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @GetMapping
    public List<UserDto> getAllUser(
            @RequestParam(required = false, name = "sort", defaultValue = "createdAt") String sortBy,
            @RequestParam(required = false, name = "direction", defaultValue = "asc") String direction
    ) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        var users = userRepository.findAllWithTodos(sort);

        return users.stream().map(userMapper::toDto).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {
        var user = userRepository.findByIdWithTodos(id)
                .orElseThrow(() -> new UserNotFoundException("No user found with id " + id));

        return ResponseEntity.ok(userMapper.toDto(user));
    }

    @PostMapping
    public ResponseEntity<UserDto> registerUser(@Valid @RequestBody UserRegistrationRequest request) {
        try {
            var user = userMapper.toEntity(request);
            User savedUser = userRepository.save(user);
            return ResponseEntity.status(HttpStatus.CREATED).body(userMapper.toDto(savedUser));
        } catch (DataIntegrityViolationException ex) {
            throw new DuplicateResourceException("Email " + request.getEmail() + " is already registered");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(
            @PathVariable Long id, @Valid @RequestBody UpdateUserRequest request) {
        if (request.getFullName() == null && request.getEmail() == null) {
            throw new IllegalArgumentException("Either full name or email are required");
        }

        User user = userRepository.findById(id).orElseThrow(() ->
                new UserNotFoundException("No user found with id " + id));

        if (request.getFullName() != null && !request.getFullName().isEmpty())
            user.setFullName(request.getFullName());
        if (request.getEmail() != null && !request.getEmail().isEmpty())
            user.setEmail(request.getEmail());

        user.setLastLogin(OffsetDateTime.now());

        userRepository.save(user);

        return ResponseEntity.ok(userMapper.toDto(user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        var user = userRepository.findById(id).orElseThrow(() ->
                new UserNotFoundException("No user found with id " + id));

        userRepository.delete(user);

        return ResponseEntity.noContent().build();
    }
}
