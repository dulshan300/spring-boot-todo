package com.ceylondev.todo.controllers;

import com.ceylondev.todo.models.TodoModel;
import com.ceylondev.todo.services.TodoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService){
        this.todoService = todoService;
    }

    @GetMapping("")
    List<TodoModel> getAll(){
        return todoService.getAll();
    }

    @PostMapping("")
    void addTodo(@RequestBody TodoModel todo){
        todoService.addTodo(todo);
    }

    @PutMapping("{id}")
    void updateTodo(@PathVariable String id,@RequestBody TodoModel todo){
        todoService.updateTodo(id,todo);
    }

    @DeleteMapping("{id}")
    void deleteTodo(@PathVariable String id){
        todoService.deleteTodo(id);
    }


}
