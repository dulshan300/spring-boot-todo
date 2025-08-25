package com.ceylondev.todo.repository;

import com.ceylondev.todo.models.TodoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<TodoModel,String> {
}
