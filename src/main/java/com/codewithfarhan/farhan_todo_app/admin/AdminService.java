package com.codewithfarhan.farhan_todo_app.admin;

import com.codewithfarhan.farhan_todo_app.user.UserDto;
import com.codewithfarhan.farhan_todo_app.user.UserMapper;
import com.codewithfarhan.farhan_todo_app.user.UserNotFoundException;
import com.codewithfarhan.farhan_todo_app.user.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class AdminService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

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
}
