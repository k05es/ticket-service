package com.k05es.ticketservice.exception;

/** Исключение конфликта данных или нарушения бизнес-правила. */
public class ResourceConflictException extends RuntimeException {
/** Инициализирует объект класса ResourceConflictException необходимыми зависимостями или данными. */
    public ResourceConflictException(String message) {
        super(message);
    }
}
