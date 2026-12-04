package com.k05es.ticketservice.exception;

/** Исключение при попытке назначить заявку недоступному или заблокированному специалисту. */
public class SpecialistUnavailableException extends ResourceConflictException {
/** Инициализирует объект класса SpecialistUnavailableException необходимыми зависимостями или данными. */
    public SpecialistUnavailableException(String message) {
        super(message);
    }
}
