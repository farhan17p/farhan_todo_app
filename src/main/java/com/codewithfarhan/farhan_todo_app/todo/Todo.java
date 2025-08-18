package com.codewithfarhan.farhan_todo_app.todo;

import com.codewithfarhan.farhan_todo_app.category.Category;
import com.codewithfarhan.farhan_todo_app.user.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
@Entity
@Table(name = "todos")
public class Todo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id",  unique = true, nullable = false)
    private Long id;

    @Column(name = "title", nullable = false, length = 255)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "due_date")
    private OffsetDateTime dueDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 50, nullable = false)
    private TodoStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name = "priority", length = 50, nullable = false)
    private TodoPriority priority;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @Column(name = "date_created",nullable = false, insertable = false, updatable = false)
    private OffsetDateTime dateCreated;

    @Column(name = "date_updated", nullable = false)
    private OffsetDateTime dateUpdated;

}