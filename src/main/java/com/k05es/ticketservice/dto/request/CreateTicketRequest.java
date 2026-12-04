package com.k05es.ticketservice.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Данные для создания заявки. */
@Getter
@Setter
@NoArgsConstructor
public class CreateTicketRequest {
    @NotBlank
    @Size(max = 50)
    @Schema(description = "Заголовок заявки", example = "Не работает свет")
    private String title;
    @NotBlank
    @Size(max = 300)
    @Schema(description = "Описание проблемы", example = "Свет в комнате не включается, когда нажимаю на выключатель")
    private String description;
    @NotNull
    @Positive
    @Schema(description = "ID клиента", example = "123")
    private Long customerId;
}