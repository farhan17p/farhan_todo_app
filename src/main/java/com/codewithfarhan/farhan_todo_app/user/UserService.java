package com.codewithfarhan.farhan_todo_app.user;

import com.codewithfarhan.farhan_todo_app.auth.LoginRequest;
import com.codewithfarhan.farhan_todo_app.common.Role;
import lombok.AllArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@AllArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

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
        var userId = (Long) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (!userId.equals(id)) {
            throw new AccessDeniedException("Access denied");
        }

        User user = userRepository.findById(userId).orElseThrow(() ->
                new UserNotFoundException("No user found with id " + userId));

        if (request.getEmail() != null && !request.getEmail().equals(user.getEmail())) {
            if (userRepository.findByEmail(request.getEmail()).isPresent()) {
                throw new DuplicateResourceException("Email " + request.getEmail() + " is already registered");
            }
            user.setEmail(request.getEmail());
        }

        if (request.getFullName() != null && !request.getFullName().isBlank() && !request.getFullName().equals(user.getFullName()) ) {
            user.setFullName(request.getFullName());
        }

        // No need to call save() here, entity is managed and will be persisted at transaction commit
        return userMapper.toDto(user);
    }

    @Transactional
    public void deleteUser(Long id, PasswordDto request) {
        var userId = (Long) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (!userId.equals(id)) {
            throw new AccessDeniedException("Access denied");
        }

        var user = userRepository.findById(userId).orElseThrow(() ->
                new UserNotFoundException("No user found with id " + id));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("Passwords is incorrect");
        }

        userRepository.delete(user);
    }
}
