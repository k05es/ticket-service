package com.k05es.ticketservice.dto.response;

import com.k05es.ticketservice.model.User;
import com.k05es.ticketservice.model.UserRole;

/** Данные пользователя после успешной регистрации или проверки логина и пароля. */
public record AuthResponse(
        Long id,
        String username,
        String email,
        UserRole role,
        String displayName
) {
/** Выполняет функциональность операции of. */
    public static AuthResponse of(User user) {
        return new AuthResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole(),
                user.getDisplayName()
        );
    }
}
