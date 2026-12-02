package com.k05es.ticketservice.exception;

/** Базовое исключение для случаев, когда запрошенный ресурс не найден. */
public abstract class ResourceNotFoundException extends RuntimeException {
/** Инициализирует объект класса ResourceNotFoundException необходимыми зависимостями или данными. */
    protected ResourceNotFoundException(String message) {
        super(message);
    }
}
