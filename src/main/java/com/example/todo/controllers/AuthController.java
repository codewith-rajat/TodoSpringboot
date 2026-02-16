package com.example.todo.controllers;

import com.example.todo.dto.LoginRequestDto;
import com.example.todo.dto.SignupRequestDto;
import com.example.todo.dto.TokenResponseDto;
import com.example.todo.services.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService service;
    public AuthController(AuthService service){ this.service = service; }

    @PostMapping("/login")
    public TokenResponseDto login(@RequestBody LoginRequestDto dto) { return service.login(dto); }

    @PostMapping("/register")
    public TokenResponseDto register(@Valid @RequestBody SignupRequestDto dto) { return service.register(dto); }
}
