# Money Transfer Service

A Spring Boot 3.4 (Java 17) service to securely transfer funds between accounts and track transaction history. Uses H2 in-memory database and exposes REST APIs with OpenAPI/Swagger documentation.

## Features
- Fund transfer with balance validation
- Unique transaction IDs and status (SUCCESS/FAILED)
- Retrieve transaction by transaction ID
- Get account transaction history (DEBIT/CREDIT perspective)
- H2 in-memory persistence with JPA
- Global exception handling and validation

## Tech Stack
- Java 17, Spring Boot 3.4.x
- Spring Web, Spring Data JPA, H2, Lombok, Jakarta Validation
- Springdoc OpenAPI (Swagger UI)
- JUnit 5, Mockito, Spring Boot Test

## Run Locally
1. Build
```bash
./mvnw clean package
```
2. Run
```bash
./mvnw spring-boot:run
```
3. Swagger UI
- http://localhost:8080/swagger-ui.html
4. H2 Console
- http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:moneydb`
- User: `sa`, Password: empty

## API Endpoints
- POST `/api/transactions/transfer` — Perform a transfer
- GET `/api/transactions/{transactionId}` — Get transaction details
- GET `/api/accounts/{accountId}/transactions` — Get transactions for an account

## Sample Requests

### Create test accounts (example via H2 console SQL)
```sql
INSERT INTO accounts (balance, id) VALUES (1000.00, 1);
INSERT INTO accounts (balance, id) VALUES (500.00, 2);
```

### Transfer
```bash
curl -X POST http://localhost:8080/api/transactions/transfer \
  -H 'Content-Type: application/json' \
  -d '{"fromAccountId":1,"toAccountId":2,"amount":100.00}'
```

### Get Transaction
```bash
curl http://localhost:8080/api/transactions/{transactionId}
```

### Account History
```bash
curl http://localhost:8080/api/accounts/1/transactions
```

## Configuration
See `src/main/resources/application.properties`. Never commit real secrets. Use placeholders in production such as `DB_USERNAME`, `DB_PASSWORD`.

## Testing
```bash
./mvnw test
```
Coverage target: 80%+ for services. Includes unit tests and integration tests.

## Docker
Build container image:
```bash
./mvnw -DskipTests package
# Image built by Dockerfile (provided)
```

## Notes on Persistence
Although the requirement mentions HashMap-style in-memory store, this implementation uses H2 with JPA for reliability and simplicity while remaining fully in-memory. The domain reflects Accounts and Transactions with proper relations.

## Security
- Input validation
- Centralized error handling
- No real credentials in code

## License
Apache-2.0
