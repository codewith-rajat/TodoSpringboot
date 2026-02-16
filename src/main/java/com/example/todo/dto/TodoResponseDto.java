package com.example.todo.dto;

public record TodoResponseDto(
        String id,
        String task,
        boolean status,
        String userId
) {
}
