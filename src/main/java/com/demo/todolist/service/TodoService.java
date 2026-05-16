package com.demo.todolist.service;

import com.demo.todolist.model.Todo;
import com.demo.todolist.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    private final TodoRepository repo;

    public TodoService(TodoRepository repo) {
        this.repo = repo;
    }

    // Get all todos
    public List<Todo> getAllTodos() {
        return repo.findAll();
    }

    // Add new todo
    public Todo addTodo(Todo todo) {
        todo.setDone(false);
        return repo.save(todo);
    }

    // Delete todo
    public String deleteTodo(int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Todo deleted successfully!";
        }
        return "Todo not found!";
    }

    // Update todo task
    public String updateTodo(int id, Todo updatedTodo) {
        return repo.findById(id).map(todo -> {
            todo.setTask(updatedTodo.getTask());
            repo.save(todo);
            return "Todo updated successfully!";
        }).orElse("Todo not found!");
    }

    // Mark done
    public String markDone(int id) {
        return repo.findById(id).map(todo -> {
            todo.setDone(true);
            repo.save(todo);
            return "Todo marked as done!";
        }).orElse("Todo not found!");
    }

    // Mark undone
    public String markUndone(int id) {
        return repo.findById(id).map(todo -> {
            todo.setDone(false);
            repo.save(todo);
            return "Todo marked as undone!";
        }).orElse("Todo not found!");
    }
}