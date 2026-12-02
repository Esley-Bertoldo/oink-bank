package com.banco.sistema_bancario.controller;

import com.banco.sistema_bancario.dto.user.UserLoginDTO;
import com.banco.sistema_bancario.dto.user.UserResponseDTO;
import com.banco.sistema_bancario.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponseDTO> login( @Valid @RequestBody UserLoginDTO dto) {

        UserResponseDTO response = userService.login(dto);

        return ResponseEntity.ok(response);
    }
}