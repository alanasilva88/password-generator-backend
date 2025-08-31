package com.example.password_generator.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.password_generator.dto.PasswordRequest;
import com.example.password_generator.service.PasswordService;
import org.springframework.web.bind.annotation.CrossOrigin;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/password")
@CrossOrigin(origins = "http://localhost:4200")

public class PasswordController {
    private final PasswordService passwordService;

    public PasswordController(PasswordService passwordService) {
        this.passwordService = passwordService;
    }

    @PostMapping("/generate")
    public String generatePassword(@Valid@RequestBody PasswordRequest request) {
        return passwordService.generatePassword(request);
    }
}
