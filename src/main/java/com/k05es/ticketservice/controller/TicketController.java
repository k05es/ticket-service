package com.k05es.ticketservice.controller;

import com.k05es.ticketservice.dto.request.CompleteTicketRequest;
import com.k05es.ticketservice.dto.request.CreateMessageRequest;
import com.k05es.ticketservice.dto.request.CreateTicketRequest;
import com.k05es.ticketservice.dto.request.UpdateTicketRequest;
import com.k05es.ticketservice.dto.response.TicketResponse;
import com.k05es.ticketservice.exception.TicketNotFoundException;
import com.k05es.ticketservice.exception.UserNotFoundException;
import com.k05es.ticketservice.mapper.TicketMapper;
import com.k05es.ticketservice.model.CustomerUser;
import com.k05es.ticketservice.model.SpecialistUser;
import com.k05es.ticketservice.model.Ticket;
import com.k05es.ticketservice.model.TicketStatus;
import com.k05es.ticketservice.model.User;
import com.k05es.ticketservice.service.TicketService;
import com.k05es.ticketservice.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

/** REST-контроллер для CRUD-операций с заявками и разграничением доступа по ролям. */
@RestController
@RequestMapping("/api/tickets")
@Tag(name = "Tickets", description = "Управление заявками с разграничением прав по ролям")
public class TicketController {

    private final TicketService ticketService;
    private final UserService userService;
    private final TicketMapper ticketMapper;

/** Инициализирует объект класса TicketController необходимыми зависимостями или данными. */
    public TicketController(TicketService ticketService, UserService userService, TicketMapper ticketMapper) {
        this.ticketService = ticketService;
        this.userService = userService;
        this.ticketMapper = ticketMapper;
    }

/** Создает новый ресурс и сохраняет результат операции createTicket. */
    @PostMapping
    /** Возвращает HTTP 403 в формате ApiError, если роль пользователя не допускает выполнение операции. */
    @PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
    @Operation(summary = "Создать заявку (CUSTOMER, ADMIN)")
    public ResponseEntity<TicketResponse> createTicket(@Valid @RequestBody CreateTicketRequest request) {
        User foundCustomer = userService.findUserById(request.getCustomerId());
        if (!(foundCustomer instanceof CustomerUser customer)) {
            throw new UserNotFoundException("Клиент с ID " + request.getCustomerId() + " не найден.");
        }
        Ticket created = ticketService.createTicket(request.getTitle(), request.getDescription(), customer);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(ticketMapper.toResponse(created));
    }

    @GetMapping
    @Operation(summary = "Получить список заявок с фильтрацией (аутентифицированные пользователи)")
    public List<TicketResponse> getTickets(@RequestParam(required = false) TicketStatus status,
                                           @RequestParam(required = false) Long customerId,
                                           @RequestParam(required = false) Long specialistId,
                                           @RequestParam(required = false) String customerEmail) {
        List<Ticket> tickets = ticketService.searchTickets(status, customerId, specialistId, customerEmail);
        List<TicketResponse> responses = new ArrayList<TicketResponse>();
        for (Ticket ticket : tickets) {
            responses.add(ticketMapper.toResponse(ticket));
        }
        return responses;
    }

/** Возвращает значение поля или выполняет поиск данных для операции getTicket. */
    @GetMapping("/{id}")
    @Operation(summary = "Получить заявку по ID (аутентифицированные пользователи)")
    public TicketResponse getTicket(@PathVariable Long id) {
        return ticketMapper.toResponse(ticketService.findTicketById(id));
    }

/** Обновляет существующий ресурс в операции updateTicket. */
    @PutMapping("/{id}")
    /** Возвращает HTTP 403 в формате ApiError, если роль пользователя не допускает выполнение операции. */
    @PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
    @Operation(summary = "Изменить заявку в статусе PENDING (CUSTOMER, ADMIN)")
    public TicketResponse updateTicket(@PathVariable Long id, @Valid @RequestBody UpdateTicketRequest request) {
        return ticketMapper.toResponse(ticketService.updateTicket(id, request));
    }

/** Удаляет ресурс или связь в операции deleteTicket. */
    @DeleteMapping("/{id}")
    /** Возвращает HTTP 403 в формате ApiError, если роль пользователя не допускает выполнение операции. */
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Удалить заявку (только ADMIN)")
    public ResponseEntity<Void> deleteTicket(@PathVariable Long id) {
        if (!ticketService.deleteTicket(id)) {
            throw TicketNotFoundException.byId(id);
        }
        return ResponseEntity.noContent().build();
    }

/** Назначает исполнителя заявке и обновляет доменное состояние заявки. */
    @PostMapping("/{id}/assign/{specialistId}")
    /** Возвращает HTTP 403 в формате ApiError, если роль пользователя не допускает выполнение операции. */
    @PreAuthorize("hasAnyRole('SPECIALIST', 'ADMIN')")
    @Operation(summary = "Назначить специалиста на заявку (SPECIALIST, ADMIN)")
    public TicketResponse assignTicket(@PathVariable Long id, @PathVariable Long specialistId) {
        User foundSpecialist = userService.findUserById(specialistId);
        if (!(foundSpecialist instanceof SpecialistUser specialist)) {
            throw new UserNotFoundException("Специалист с ID " + specialistId + " не найден.");
        }
        ticketService.assignTicketToSpecialist(id, specialist);
        return ticketMapper.toResponse(ticketService.findTicketById(id));
    }

    @PostMapping("/{id}/complete")
    /** Возвращает HTTP 403 в формате ApiError, если роль пользователя не допускает выполнение операции. */
    @PreAuthorize("hasAnyRole('SPECIALIST', 'ADMIN')")
    @Operation(summary = "Завершить заявку и выставить оценку (SPECIALIST, ADMIN)")
    public TicketResponse completeTicket(@PathVariable Long id,
                                         @Valid @RequestBody CompleteTicketRequest request) {
        ticketService.completeTicket(id, request.getRating());
        return ticketMapper.toResponse(ticketService.findTicketById(id));
    }

/** Проверяет необходимое условие и возвращает логический результат операции cancelTicket. */
    @PostMapping("/{id}/cancel")
    /** Возвращает HTTP 403 в формате ApiError, если роль пользователя не допускает выполнение операции. */
    @PreAuthorize("hasAnyRole('CUSTOMER', 'SPECIALIST', 'ADMIN')")
    @Operation(summary = "Отменить заявку (CUSTOMER, SPECIALIST, ADMIN)")
    public TicketResponse cancelTicket(@PathVariable Long id) {
        ticketService.cancelTicket(id);
        return ticketMapper.toResponse(ticketService.findTicketById(id));
    }

/** Добавляет связанный объект в операции addMessage. */
    @PostMapping("/{id}/messages")
    @Operation(summary = "Добавить сообщение в заявку (аутентифицированные участники)")
    public TicketResponse addMessage(@PathVariable Long id, @Valid @RequestBody CreateMessageRequest request) {
        User sender = userService.findUserById(request.getSenderId());
        ticketService.addMessageToTicket(id, sender, request.getText());
        return ticketMapper.toResponse(ticketService.findTicketById(id));
    }
}
