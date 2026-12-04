package com.k05es.ticketservice.exception;

/** Исключение при попытке удалить завершённую заявку, участвующую в статистике. */
public class CompletedTicketDeletionException extends ResourceConflictException {
/** Инициализирует объект класса CompletedTicketDeletionException необходимыми зависимостями или данными. */
    public CompletedTicketDeletionException(String message) {
        super(message);
    }
}
