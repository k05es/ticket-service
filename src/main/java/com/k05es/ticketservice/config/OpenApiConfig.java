package com.k05es.ticketservice.config;

import com.k05es.ticketservice.dto.response.ApiError;
import io.swagger.v3.core.converter.ModelConverters;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.responses.ApiResponses;
import java.util.Collections;
import java.util.Map;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Настройка Swagger/OpenAPI с HTTP Basic-аутентификацией и типовыми ответами об ошибках ApiError. */
@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Ticket Service API",
                version = "1.0",
                description = "REST API сервиса обработки заявок пользователей (Spring Security, роли и логирование). "
                        + "Для защищённых запросов используйте логин и пароль через HTTP Basic."),
        security = @SecurityRequirement(name = OpenApiConfig.BASIC_AUTH))
@SecurityScheme(
        name = OpenApiConfig.BASIC_AUTH,
        type = SecuritySchemeType.HTTP,
        scheme = "basic",
        description = "Логин и пароль пользователя (HTTP Basic).")
/** Реализует компонент предметной области или программной конфигурации class. */
public class OpenApiConfig {

    public static final String BASIC_AUTH = "basicAuth";

/** Выполняет функциональность операции commonErrorResponsesCustomizer. */
    @Bean
    public OpenApiCustomizer commonErrorResponsesCustomizer() {
        return openApi -> {
            registerApiErrorSchema(openApi);
            if (openApi.getPaths() == null) {
                return;
            }
            openApi.getPaths().forEach((path, item) -> {
                boolean publicPath = path.startsWith("/api/auth");
                for (Operation operation : item.readOperations()) {
                    ApiResponses responses = operation.getResponses();
                    if (responses == null) {
                        responses = new ApiResponses();
                        operation.setResponses(responses);
                    }

                    if (publicPath) {
                        operation.setSecurity(Collections.emptyList());
                        addIfAbsent(responses, "400", "Некорректное тело запроса или данные не прошли валидацию");
                        if (path.endsWith("/login")) {
                            addIfAbsent(responses, "401", "Неверный логин или пароль");
                        }
                        if (path.endsWith("/register")) {
                            addIfAbsent(responses, "409", "Логин или email уже заняты");
                            responses.remove("200");
                        }

                    } else {
                        addIfAbsent(responses, "401", "Не выполнена HTTP Basic-аутентификация");
                        addIfAbsent(responses, "403", "Недостаточно прав для роли пользователя");
                        addIfAbsent(responses, "409", "Операция конфликтует с текущим состоянием заявки или пользователя");
                    }

                    if (operation.getOperationId() != null) {
                        String operationId = operation.getOperationId();
                        if (operationId.startsWith("create") || operationId.equals("register")) {
                            responses.remove("200");
                            addIfAbsent(responses, "201", "Ресурс успешно создан");
                        } else if (operationId.startsWith("delete")) {
                            responses.remove("200");
                            addIfAbsent(responses, "204", "Ресурс успешно удалён");
                        }
                    }

                    if (path.contains("{id}") || path.contains("{specialistId}")) {
                        addIfAbsent(responses, "404", "Указанный пользователь или заявка не найдена");
                    }
                    addIfAbsent(responses, "500", "Внутренняя ошибка сервера");
                    attachErrorBody(responses);
                }
            });
        };
    }

    private void registerApiErrorSchema(OpenAPI openApi) {
        if (openApi.getComponents() == null) {
            openApi.setComponents(new Components());
        }
        Map<String, Schema> schemas = ModelConverters.getInstance().readAll(ApiError.class);
        schemas.forEach((name, schema) -> openApi.getComponents().addSchemas(name, schema));
    }

    private void addIfAbsent(ApiResponses responses, String code, String description) {
        if (!responses.containsKey(code)) {
            responses.addApiResponse(code, new ApiResponse().description(description));
        }
    }

    private void attachErrorBody(ApiResponses responses) {
        responses.forEach((code, response) -> {
            boolean isError = code.startsWith("4") || code.startsWith("5");
            if (errorWithoutContent(isError, response)) {
                Schema ref = new Schema().$ref("#/components/schemas/ApiError");
                response.setContent(new Content()
                        .addMediaType("application/json", new MediaType().schema(ref)));
            }
        });
    }

    private boolean errorWithoutContent(boolean isError, ApiResponse response) {
        return isError && (response.getContent() == null || response.getContent().isEmpty());
    }
}
