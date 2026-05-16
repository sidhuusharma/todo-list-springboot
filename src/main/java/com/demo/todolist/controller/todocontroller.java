package com.demo.todolist.controller;

import com.demo.todolist.model.Todo;
import com.demo.todolist.service.TodoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class todocontroller {

    private final TodoService service;

    public todocontroller(TodoService service) {
        this.service = service;
    }

    @PostMapping("/addTodo")
    public Todo addTodo(@RequestBody Todo todo) {
        return service.addTodo(todo);
    }

    @GetMapping("/getTodos")
    public List<Todo> getTodos() {
        return service.getAllTodos();
    }

    @DeleteMapping("/deleteTodo/{id}")
    public String deleteTodo(@PathVariable int id) {
        return service.deleteTodo(id);
    }

    @PutMapping("/updateTodo/{id}")
    public String updateTodo(@PathVariable int id, @RequestBody Todo updatedTodo) {
        return service.updateTodo(id, updatedTodo);
    }

    @PutMapping("/markDone/{id}")
    public String markDone(@PathVariable int id) {
        return service.markDone(id);
    }

    @PutMapping("/markUndone/{id}")
    public String markUndone(@PathVariable int id) {
        return service.markUndone(id);
    }
}