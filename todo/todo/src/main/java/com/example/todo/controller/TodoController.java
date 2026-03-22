package com.example.todo.controller;

import com.example.todo.model.Todo;
import com.example.todo.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {
    @Autowired
    private TodoService todoService;
    @PostMapping("/add")
    public Todo addTodo(@RequestBody Todo todo) {
        return todoService.addTodo(todo);
    }

    @GetMapping("/user/{userId}")
    public List<Todo> getTodos(@PathVariable String userId) {
        return todoService.getTodosByUser(userId);
    }

    @PutMapping("/update/{id}")
    public Todo updateStatus(@PathVariable String id,
                             @RequestParam String status) {
        return todoService.updateStatus(id, status);
    }
}
