package com.k05es.ticketservice.exception;

/** Исключение при попытке удалить пользователя, связанного с заявками, сообщениями или администраторами. */
public class UserHasDependenciesException extends ResourceConflictException {
/** Инициализирует объект класса UserHasDependenciesException необходимыми зависимостями или данными. */
    public UserHasDependenciesException(String message) {
        super(message);
    }
}
