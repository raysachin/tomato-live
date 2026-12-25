# Persistence Conventions

## 1. Package Structure

Production persistence classes will be organized by business module.

Example:

```text
com.tomato.live
|-- order
|   |-- entity
|   |-- repository
|   |-- service
|   |-- controller
|   |-- dto
|-- rider
|   |-- entity
|   |-- repository
|   |-- service
|-- payment
    |-- entity
    |-- repository
    |-- service
```

Test-only persistence fixtures belong under `src/test/java`, not in production packages.

## 2. Entity Conventions

- Use JPA `@Entity` to map Java classes to database tables.
- Define table and column mappings explicitly where appropriate.
- Use a protected no-argument constructor for JPA.
- Keep business logic out of entity persistence mappings unless it directly represents domain behavior.

## 3. Repository Conventions

- Use Spring Data JPA repository interfaces.
- Extend `JpaRepository` for standard CRUD and persistence operations.
- Keep database access and query definitions in repositories.
- Keep business rules and use-case logic in service classes.

## 4. Transaction Management

- Define transaction boundaries at the service layer.
- Use `@Transactional` for operations that require atomic database changes.
- Use `@Transactional(readOnly = true)` for read-only service operations where appropriate.
- Keep transactions short.
- Do not hold database transactions open while waiting for external API calls or asynchronous processing.

## 5. Schema Management

- Flyway will manage database schema creation and changes through versioned SQL migrations.
- Hibernate must not automatically modify the production database schema.
- The production configuration currently uses `ddl-auto: none`.
- After Flyway migrations are introduced, Hibernate schema validation will be configured using `ddl-auto: validate`.
- The test profile uses `create-drop` with the separate `tomato_live_test` database.

## 6. Persistence Testing

- Repository integration tests must use the dedicated test database.
- Test database configuration must remain separate from the development database.
- Verify persistence operations and transaction rollback behavior.
- Test-only entities and repositories must not become part of production application code.