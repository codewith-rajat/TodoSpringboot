package com.example.todo.controllers;

import com.example.todo.dto.TodoRequestDto;
import com.example.todo.dto.TodoResponseDto;
import com.example.todo.services.TodoService;
import com.example.todo.utils.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
public class TodoController {

    private final TodoService service;
    private final JwtUtil jwtUtil;

    public TodoController(TodoService service, JwtUtil jwtUtil){
        this.service = service;
        this.jwtUtil = jwtUtil;
    }

    private void checkToken(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new RuntimeException("Invalid Token");
        }
        String token = authHeader.substring(7);
        jwtUtil.validateTokenAndGetEmail(token);
    }

    @PostMapping("/addtask")
    public TodoResponseDto addTask(@RequestHeader(value="Authorization") String authHeader,
                                   @Valid @RequestBody TodoRequestDto dto){
        checkToken(authHeader);
        return service.addTask(dto);
    }

    @GetMapping("/tasks")
    public List<TodoResponseDto> getTasks(){
        return service.getTasks();
    }

    @GetMapping("/tasks/{id}")
    public TodoResponseDto getTasksById(@PathVariable String id){
        return service.getTaskById(id);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteTask(@PathVariable String id){
        service.deleteTask(id);
    }
}
