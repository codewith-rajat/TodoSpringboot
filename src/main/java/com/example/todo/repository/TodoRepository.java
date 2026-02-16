package com.example.todo.repository;

import com.example.todo.models.TodoModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TodoRepository extends MongoRepository<TodoModel, String> {
}
