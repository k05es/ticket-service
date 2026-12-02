package com.k05es.ticketservice.exception;

/** Исключение при недопустимом статусе заявки для запрошенной операции. */
public class InvalidTicketStateException extends ResourceConflictException {
/** Инициализирует объект класса InvalidTicketStateException необходимыми зависимостями или данными. */
    public InvalidTicketStateException(String message) {
        super(message);
    }
}
