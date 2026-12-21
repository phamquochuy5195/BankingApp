# BankingApp

A RESTful banking backend built with **Java 21** and **Spring Boot**. It manages customers, login accounts, bank accounts and money transactions (transfer, deposit, withdraw).

> **Status:** a learning project built to practice Spring Boot and layered architecture, still in development. The domain model, service layer and validation are in place. The application entry point, database configuration and some endpoints are still being completed (see [Roadmap](#roadmap)).

## Tech stack

| Area | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 4 (Web, Data JPA, Validation, Security) |
| Persistence | Spring Data JPA / Hibernate |
| Security | BCrypt password hashing (Spring Security) |
| Boilerplate | Lombok |
| Build | Maven |
| IDE | IntelliJ IDEA |

## Features

- **Customer management**: create, view, update and delete customers, with unique email and phone number checks.
- **Login accounts**: create login accounts with password strength rules, store passwords hashed with BCrypt, change username and password.
- **Bank accounts**: personal and business accounts with a status (active, inactive, blocked, closed).
- **Transactions**: transfer between accounts, deposit and withdraw, each recorded with type, status and timestamp. Transfers run inside a single database transaction (`@Transactional`).
- **Input validation**: Jakarta Bean Validation on every request (name format, email, international phone format `+84...`, username and password patterns).
- **Business rules**: a separate validation layer throws `BusinessException` for rule violations such as duplicate email or insufficient balance.

## Architecture

The project follows a classic layered architecture:

```
Controller  →  Service (interface + impl)  →  Repository  →  Database
     ↑               ↑
    DTO         Validation / Mapper
```

```
src/main/java/com/BankingApp
├── config        # Spring configuration (password encoder)
├── controller    # REST endpoints
├── dto           # Request / response objects per domain (user, authUser, account, transaction)
├── entities      # JPA entities: Users, AuthUser, Account, Transaction
├── enums         # UserStatus, AccountType, AccountStatus, TransactionType, TransactionStatus
├── exceptions    # BusinessException
├── mapper        # Entity ↔ DTO conversion
├── repository    # Spring Data JPA repositories
├── service       # Service interfaces
│   ├── impl        # Business logic
│   └── validation  # Business rule checks
└── utils
```

### Domain model

```
Users 1 ── 1 AuthUser          (login credentials)
Users 1 ── * Account           (bank accounts)
Account 1 ── * Transaction     (as sender or receiver)
```

| Entity | Main fields |
|---|---|
| `Users` | fullName, email, phoneNumber, status, createdTime, createdLocation |
| `AuthUser` | username, password (BCrypt), lastLogin |
| `Account` | accountNumber, balance (`BigDecimal`), type, status |
| `Transaction` | amount, type, status, createdTime, fromAccount, toAccount |

Money is stored as `BigDecimal` to avoid floating-point rounding errors.

## API (planned)

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/users` | Create a customer |
| GET | `/api/users/{id}` | Get a customer |
| GET | `/api/users` | List customers |
| PUT | `/api/users/{id}` | Update a customer |
| DELETE | `/api/users/{id}` | Delete a customer |
| POST | `/api/auth-users` | Create a login account |
| GET | `/api/auth-users/{id}` | Get a login account |
| PUT | `/api/auth-users/{id}` | Update username |
| DELETE | `/api/auth-users/{id}` | Delete a login account |

Account and transaction endpoints (transfer, deposit, withdraw, history) will follow.

## Getting started

Requirements: JDK 21, Maven, and a relational database (for example MySQL or PostgreSQL).

```bash
git clone https://github.com/phamquochuy5195/BankingApp.git
cd BankingApp
mvn clean install
```

Database connection settings go in `src/main/resources/application.properties`. Keep real credentials out of Git: use environment variables, for example:

```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
```

## Roadmap

- [ ] Spring Boot entry point (`@SpringBootApplication`) and database configuration
- [ ] Base paths for controllers (`/api/users`, `/api/auth-users`)
- [ ] Account and transaction controllers
- [ ] Global exception handler (`@RestControllerAdvice`) returning clean error responses
- [ ] JWT login and endpoint authorization
- [ ] Unit and integration tests
- [ ] API documentation with Swagger / OpenAPI

## Author

**Pham Quoc Huy** · [GitHub](https://github.com/phamquochuy5195)
