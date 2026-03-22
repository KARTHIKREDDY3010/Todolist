package com.example.todo.service;

import com.example.todo.model.Todo;
import com.example.todo.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    @Autowired
    private TodoRepository todoRepository;

    public Todo addTodo(Todo todo) {
        return todoRepository.save(todo);
    }

    public List<Todo> getTodosByUser(String userId) {
        return todoRepository.findByUserId(userId);
    }

    public Todo updateStatus(String id, String status) {
        Todo todo = todoRepository.findById(id).orElse(null);
        if (todo != null) {
            todo.setStatus(status);
            return todoRepository.save(todo);
        }
        return null;
    }
}
