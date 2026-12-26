
# API Contract Conventions

## 1. Request and Response DTOs

- Use dedicated request DTOs for incoming API payloads.
- Use dedicated response DTOs for outgoing API responses.
- Keep DTOs separate from JPA entities.
- Never expose persistence entities directly through controllers.
- Do not expose internal fields such as password hashes, database-only metadata, or internal implementation details.
- Prefer Java records for immutable request and response DTOs where appropriate.
- Place DTOs inside the corresponding business module's `dto` package.

Example:

```text
com.tomato.live
|-- auth
|   |-- controller
|   |-- dto
|       |-- LoginRequest.java
|       |-- LoginResponse.java
|-- order
|   |-- controller
|   |-- dto
```

## 2. Request Validation

- Use Jakarta Bean Validation annotations to validate incoming request data.
- Apply `@Valid` to request bodies in controller methods.
- Use `@NotNull` for mandatory non-null values.
- Use `@NotBlank` for mandatory strings.
- Use `@Email` for email addresses.
- Use `@Size` for string and collection length limits.
- Use `@Positive` or `@PositiveOrZero` for numeric constraints as required by the business rules.
- Use `@DecimalMin` and `@DecimalMax` for numeric ranges.
- Define meaningful validation messages.
- Keep validation rules close to the request DTO fields.

Examples of future business validations:

- Order quantities must be positive.
- Latitude must be between -90 and 90.
- Longitude must be between -180 and 180.
- Required identifiers must not be null.
- Enum values must belong to the supported domain.

## 3. Enum and JSON Validation

- Use Java enums for fields with a predefined set of supported values.
- Invalid enum values received through JSON must be rejected with HTTP 400.
- Do not silently convert unknown enum values into valid business states.
- Handle malformed JSON and unreadable request bodies consistently.
- Introduce custom deserialization only when an API contract explicitly requires special handling.

## 4. Error Response Conventions

- Use a consistent error response structure across API endpoints.
- Include success, message, errorCode, timestamp, and path.
- Include fieldErrors for request validation failures.
- Each field error must identify the field and its validation message.
- Return HTTP 400 for invalid request data.
- Return HTTP 401 for authentication failures.
- Return HTTP 403 for authorization failures.
- Return HTTP 404 for missing resources.
- Return HTTP 500 for unexpected server errors.
- Do not expose stack traces, SQL details, or internal exception information to API clients.

## 5. Controller and Service Responsibilities

- Controllers handle HTTP requests and responses.
- Controllers validate incoming request DTOs and delegate use cases to services.
- Services implement business rules and coordinate application operations.
- Repositories handle persistence operations.
- Map entities to response DTOs before returning API responses.
- Do not place business logic inside controllers.

## 6. API Contract Testing

- Use MockMvc integration tests to verify HTTP behavior.
- Test valid request payloads.
- Test missing, blank, malformed, and out-of-range values.
- Verify field-level validation error responses.
- Verify invalid enum values return HTTP 400.
- Verify response DTOs do not expose internal persistence fields.
- Verify authentication and authorization behavior independently from request validation.
