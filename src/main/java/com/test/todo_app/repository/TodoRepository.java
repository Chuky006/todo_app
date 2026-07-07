package com.test.todo_app.repository;

import com.test.todo_app.model1.Todo;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TodoRepository extends JpaRepository<Todo, Long> {
}
