package com.codewithfarhan.farhan_todo_app.user;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    @EntityGraph(attributePaths = "todos")
    @Query("select u from User u")
    List<User> findAllWithTodos(Sort sort);
}