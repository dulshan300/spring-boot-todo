package com.ceylondev.todo.services;

import com.ceylondev.todo.models.TodoModel;
import com.ceylondev.todo.repository.TodoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TodoService {

    private TodoRepository repository;

    public TodoService(TodoRepository todoRepository){
        this.repository= todoRepository;
    }

    public List<TodoModel> getAll() {
         return repository.findAll(Sort.by(Sort.Direction.DESC,"createdAt"));
    }

    public void addTodo(TodoModel todo){
        repository.save(todo);
    }

    public void updateTodo(String id,TodoModel todo){
        TodoModel t = this.checkTodo(id);
        t.setTitle(todo.getTitle());
        t.setCompleted(todo.isCompleted());
        repository.save(t);
    }

    public void deleteTodo(String id){
        TodoModel t = this.checkTodo(id);
        repository.delete(t);
    }

    private TodoModel checkTodo(String id){
        TodoModel t = repository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Todo Not found"));
        return t;
    }
}
