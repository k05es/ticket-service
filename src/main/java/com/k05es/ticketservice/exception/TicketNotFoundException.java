package com.k05es.ticketservice.exception;

/** Исключение, возникающее, если заявка не найдена. */
public class TicketNotFoundException extends ResourceNotFoundException {
/** Инициализирует объект класса TicketNotFoundException необходимыми зависимостями или данными. */
    public TicketNotFoundException(String message) {
        super(message);
    }

/** Выполняет функциональность операции byId. */
    public static TicketNotFoundException byId(Long id) {
        return new TicketNotFoundException("Заявка с ID " + id + " не найдена.");
    }
}
