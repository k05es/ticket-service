package com.k05es.ticketservice.controller;

import com.k05es.ticketservice.dto.request.LoginRequest;
import com.k05es.ticketservice.dto.request.RegisterRequest;
import com.k05es.ticketservice.dto.response.AuthResponse;
import com.k05es.ticketservice.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** REST-контроллер регистрации и проверки логина и пароля. */
@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "Регистрация клиентов и аутентификация по логину и паролю")
public class AuthController {

    private final AuthService authService;

/** Инициализирует объект класса AuthController необходимыми зависимостями или данными. */
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

/** Регистрирует нового пользователя и возвращает данные созданной учетной записи. */
    @PostMapping("/register")
    @Operation(summary = "Регистрация нового клиента (роль CUSTOMER)")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(request));
    }

/** Проверяет логин и пароль и возвращает данные аутентифицированного пользователя. */
    @PostMapping("/login")
    @Operation(summary = "Проверка логина и пароля")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
