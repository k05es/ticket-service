package com.k05es.ticketservice.exception;

/** Исключение при некорректных входных данных или параметрах запроса. */
public class InvalidRequestException extends IllegalArgumentException {
/** Инициализирует объект класса InvalidRequestException необходимыми зависимостями или данными. */
    public InvalidRequestException(String message) {
        super(message);
    }
}
