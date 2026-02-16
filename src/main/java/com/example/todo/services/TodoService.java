package com.example.todo.services;

import com.example.todo.dto.TodoRequestDto;
import com.example.todo.dto.TodoResponseDto;
import com.example.todo.models.TodoModel;
import com.example.todo.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService{
    private final TodoRepository repository;
    public TodoService(TodoRepository repository) { this.repository = repository; }

    public TodoResponseDto addTask(TodoRequestDto dto){
        TodoModel todo = new TodoModel();
        todo.setTask(dto.getTask());
        todo.setStatus(false);

        TodoModel savedTodo = repository.save(todo);
        return new TodoResponseDto(
                savedTodo.getId(),
                savedTodo.getTask(),
                savedTodo.isStatus(),
                savedTodo.getUserId()
        );
    }

    public List<TodoResponseDto> getTasks(){
        return repository.findAll()
                .stream()
                .map(task -> new TodoResponseDto(
                        task.getId(),
                        task.getTask(),
                        task.isStatus(),
                        task.getUserId()))
                .toList();
    }

    public TodoResponseDto getTaskById(String id){
        TodoModel todo =  repository.findById(id)
                .orElseThrow(()-> new RuntimeException("Student not found with id" + id));
        return new TodoResponseDto(
                todo.getId(),
                todo.getTask(),
                todo.isStatus(),
                todo.getUserId()
        );
    }

    public void deleteTask(String id){
        repository.deleteById(id);
    }
}
