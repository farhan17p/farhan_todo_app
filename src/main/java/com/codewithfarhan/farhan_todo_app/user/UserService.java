package com.codewithfarhan.farhan_todo_app.user;

import com.codewithfarhan.farhan_todo_app.common.Role;
import lombok.AllArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@AllArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public List<UserDto> getAllUsers(String sortBy, String direction) {
        List<String> allowedSortFields = List.of("id", "fullName", "email", "createdAt", "lastLogin");
        if (!allowedSortFields.contains(sortBy)) {
            throw new IllegalArgumentException("Invalid sort field: " + sortBy);
        }

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        var users = userRepository.findAllWithTodos(sort);

        return users.stream().map(userMapper::toDto).toList();
    }

    public UserDto getUserById(Long id) {
        var user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("No user found with id " + id));
        return userMapper.toDto(user);
    }

    @Transactional
    public UserDto registerUser(UserRegistrationRequest request) {
        try {
            var user = userMapper.toEntity(request);
            user.setPassword(passwordEncoder.encode(request.getPassword()));
            user.setRole(Role.USER);
            User savedUser = userRepository.save(user);
            return userMapper.toDto(savedUser);
        } catch (DataIntegrityViolationException ex) {
            throw new DuplicateResourceException("Email " + request.getEmail() + " is already registered");
        }
    }

    @Transactional
    public UserDto updateUser(Long id, UpdateUserRequest request) {
        User user = userRepository.findById(id).orElseThrow(() ->
                new UserNotFoundException("No user found with id " + id));

        if (request.getFullName() != null && !request.getFullName().isEmpty())
            user.setFullName(request.getFullName());
        if (request.getEmail() != null && !request.getEmail().isEmpty())
            user.setEmail(request.getEmail());

        // No need to call save() here, entity is managed and will be persisted at transaction commit
        return userMapper.toDto(user);
    }

    @Transactional
    public void deleteUser(Long id) {
        var user = userRepository.findById(id).orElseThrow(() ->
                new UserNotFoundException("No user found with id " + id));

        userRepository.delete(user);
    }
}
