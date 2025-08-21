# AI Extract API (Spring Boot)

Secure, modular REST API with JWT auth, MySQL/H2, reporting, auditing, and pluggable AI extraction.

## Build & Run

```bash
# Build
./mvnw clean package

# Dev (H2)
SPRING_PROFILES_ACTIVE=dev java -jar target/EmployeeApp-0.0.1-SNAPSHOT.jar

# Prod (MySQL)
SPRING_PROFILES_ACTIVE=prod DB_URL="jdbc:mysql://localhost:3306/app" DB_USERNAME=user DB_PASSWORD=pass \
java -jar target/EmployeeApp-0.0.1-SNAPSHOT.jar
```

## Auth
- Register: POST /auth/register {"username","password","role"}
- Login: POST /auth/login {"username","password"}
- Use `Authorization: Bearer <token>` for subsequent requests.

## Key Endpoints
- Employees: /api/employees (ADMIN create/update/delete; USER/ADMIN read)
- Extraction: POST /api/extraction/upload, GET /api/extraction/document/{documentId}
- Reporting: GET /api/reporting/counts (ADMIN)
- OpenAPI: /swagger-ui.html
- Actuator: /actuator/health

## Configuration
- Profiles: dev (H2), prod (MySQL via env). See `application.yml`.
- JWT: configure `security.jwt.secret` (Base64) and `security.jwt.expiration-seconds`.

## Notes
- Audit logs persisted for each request.
- Tracing header `X-Trace-Id` added to responses.
- AI extraction uses a simple rule-based provider; swap with LLM provider as needed.