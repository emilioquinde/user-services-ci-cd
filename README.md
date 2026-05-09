# User Services API

Microservice for user registration with in-memory storage and centralized logging.

## Technologies
- Java 21
- Spring Boot 4.0.6
- Spring AOP
- Spring Validation
- Lombok
- JUnit 5 / Mockito

## API Documentation

### Register User
**Endpoint**: `POST /api/v1/users`

**Request Body**:
```json
{
  "nombre": "string",
  "apellido": "string",
  "direccion": "string",
  "telefono": "string",
  "correo": "user@example.com"
}
```

**Responses**:
- `201 Created`: User successfully registered.
- `400 Bad Request`: Missing fields or duplicate email ("usuario existente").

## Running the Application
```bash
./gradlew bootRun
```

## Running Tests
```bash
./gradlew test
```
