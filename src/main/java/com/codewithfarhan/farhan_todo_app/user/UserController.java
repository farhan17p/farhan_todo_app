package com.codewithfarhan.farhan_todo_app.user;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
}
