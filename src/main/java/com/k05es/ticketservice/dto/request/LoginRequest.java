package com.k05es.ticketservice.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Запрос на вход в систему по логину и паролю. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {

    @NotBlank(message = "Логин обязателен")
    @Schema(description = "Логин пользователя")
    private String username;

    @NotBlank(message = "Пароль обязателен")
    @Schema(description = "Пароль пользователя")
    private String password;
}
