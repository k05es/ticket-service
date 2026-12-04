package com.k05es.ticketservice.exception;

/** Исключение, возникающее, если пользователь не найден. */
public class UserNotFoundException extends ResourceNotFoundException {
/** Инициализирует объект класса UserNotFoundException необходимыми зависимостями или данными. */
    public UserNotFoundException(String message) {
        super(message);
    }

/** Выполняет функциональность операции byId. */
    public static UserNotFoundException byId(Long id) {
        return new UserNotFoundException("Пользователь с ID " + id + " не найден.");
    }
}
