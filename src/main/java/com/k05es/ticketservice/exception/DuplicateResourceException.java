package com.k05es.ticketservice.exception;

/** Исключение при попытке создать или обновить ресурс с уже занятым уникальным значением. */
public class DuplicateResourceException extends ResourceConflictException {
/** Инициализирует объект класса DuplicateResourceException необходимыми зависимостями или данными. */
    public DuplicateResourceException(String message) {
        super(message);
    }
}
