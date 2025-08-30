package com.codewithfarhan.farhan_todo_app.user;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    @EntityGraph(attributePaths = "todos")
    @Query("select u from User u")
    List<User> findAllWithTodos(Sort sort);

    @EntityGraph(attributePaths = "todos")
    @Query("select u from User u where u.id = :id")
    Optional<User> findByIdWithTodos(@Param("id") Long id);

    @EntityGraph(attributePaths = "todos")
    @Query("select u from User u where u.email = :email")
    Optional<User> findByEmail(@Param("email") String email);
}