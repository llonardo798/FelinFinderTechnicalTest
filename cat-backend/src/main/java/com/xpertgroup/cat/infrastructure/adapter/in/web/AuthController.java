package com.xpertgroup.cat.infrastructure.adapter.in.web;

import com.xpertgroup.cat.domain.model.User;
import com.xpertgroup.cat.domain.port.in.AuthUseCase;
import com.xpertgroup.cat.infrastructure.adapter.in.web.dto.JwtResponse;
import com.xpertgroup.cat.infrastructure.adapter.in.web.dto.LoginRequest;
import com.xpertgroup.cat.infrastructure.adapter.in.web.dto.RegisterRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthUseCase authUseCase;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody RegisterRequest registerRequest) {
        User user = User.builder()
                .firstName(registerRequest.getFirstName())
                .lastName(registerRequest.getLastName())
                .username(registerRequest.getUsername())
                .email(registerRequest.getEmail())
                .password(registerRequest.getPassword())
                .age(registerRequest.getAge())
                .build();
        authUseCase.register(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(Collections.singletonMap("code", "SUCCESS"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
        String token = authUseCase.login(loginRequest.getUsername(), loginRequest.getPassword());
        return ResponseEntity.ok(new JwtResponse(token));
    }
}
