# Ticket Service

REST-сервис учета и обработки заявок пользователей, разработанный на Java и Spring Boot.

## Назначение

Приложение обеспечивает:

- регистрацию клиентов;
- аутентификацию по логину и паролю через HTTP Basic;
- разграничение доступа для ролей `ADMIN`, `SPECIALIST` и `CUSTOMER`;
- создание и обработку заявок;
- назначение специалистов;
- отправку сообщений;
- хранение данных в PostgreSQL;
- документирование REST API через Swagger/OpenAPI;
- консольное и файловое логирование;
- unit-тестирование без реального подключения к базе данных.

## Технологии

- Java 17;
- Spring Boot;
- Spring MVC;
- Spring Security;
- Spring Data JPA;
- PostgreSQL;
- Maven;
- Swagger/OpenAPI;
- BCrypt;
- Logback;
- JUnit 5;
- Mockito.

## Структура проекта

- `config` — конфигурация безопасности, Swagger, паролей и администратора;
- `concurrent` — многопоточная обработка заявок;
- `controller` — REST-контроллеры аутентификации, пользователей и заявок;
- `dto/request` — входные параметры REST-запросов;
- `dto/response` — выходные DTO и формат ошибок;
- `exception` — доменные исключения и глобальный обработчик;
- `mapper` — преобразование сущностей и DTO;
- `model` — доменные модели и перечисления;
- `repository` — репозитории Spring Data JPA;
- `security` — HTTP Basic и обработка ошибок безопасности;
- `service` — интерфейсы и реализации бизнес-логики;
- `src/test/java` — unit-тесты.

## Запуск

```powershell
.\mvnw.cmd spring-boot:run
```

Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html
```

OpenAPI:

```text
http://localhost:8080/v3/api-docs
```

## Тестирование

```powershell
.\mvnw.cmd clean verify
```

При тестировании PostgreSQL не используется. Репозитории заменяются mock-объектами.

