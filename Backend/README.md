# Oink Bank - Banking System

A RESTful banking backend built with **Java 25 and Spring Boot**, developed as an academic project to apply backend development concepts, layered architecture, database persistence, business rules, REST APIs, and deployment.

The system provides core banking operations such as client registration, authentication, account management, balance inquiries, account statements, and money transfers.

---

## Overview

Oink Bank is a banking system designed to simulate basic digital banking operations. Its backend is responsible for processing requests, enforcing business rules, managing account operations, and communicating with the database.

The project follows a layered architecture to separate responsibilities, improve code organization, and facilitate maintenance and future development.

## Features

- Client registration
- User login using CPF and password
- Automatic creation of a client, user, and bank account during registration
- Account information and balance inquiries
- Transaction statement retrieval
- Account deactivation and reactivation
- Account status management
- Account-to-account transfers
- Transaction PIN validation
- Transfer amount validation
- Business rules and centralized exception handling
- REST API documentation with Swagger UI
- Environment-specific configurations
- Frontend and backend integration

## Technologies

| Technology | Purpose |
|---|---|
| Java 25 | Main programming language |
| Spring Boot | Backend application framework |
| Spring Web | REST API development and HTTP request handling |
| Spring Data JPA | Data access and repository abstraction |
| Hibernate | ORM and entity-to-database mapping |
| Maven | Dependency management and build automation |
| MySQL | Relational database |
| H2 Database | Database for the test environment |
| Bean Validation | Request data validation |
| Swagger / OpenAPI | API documentation and endpoint exploration |
| Git & GitHub | Version control and collaboration |
| Render | Backend deployment |

## Architecture

The project uses a layered architecture, separating the application into components with distinct responsibilities.

```text
Client / Frontend
       |
       v
    Controller
       |
       v
     Service
       |
       v
   Repository
       |
       v
    Database
```

### Layers

| Layer | Responsibility |
|---|---|
| **Controller** | Receives HTTP requests, handles API entry points, and returns HTTP responses. |
| **Service** | Contains business logic, validations, and application rules. |
| **Repository** | Handles data access and persistence operations. |
| **Entity** | Represents domain objects mapped to database tables. |
| **DTO (Data Transfer Object)** | Defines the data structures used to receive requests and return responses. |
| **Config** | Holds application configurations, including cross-origin communication settings. |
| **Exception** | Contains custom exceptions and centralized error handling. |

This structure helps maintain separation of concerns, reducing coupling between components and making the codebase easier to maintain and evolve.

## Domain Model

The system is organized around four main entities:

| Entity | Description |
|---|---|
| **Client** | Stores the client's personal and registration information. |
| **User** | Stores login credentials and is associated with a client. |
| **Account** | Represents the client's bank account, including its balance and status. |
| **Transfer** | Represents a transaction between two bank accounts. |

During registration, the system automatically creates the client, their user record, and a bank account.

Each client is associated with one bank account.

## Business Rules

### Account Status

Accounts have three possible statuses:

- `ACTIVE` - the account can perform transactions.
- `DEACTIVATED` - the account cannot send or receive transfers.
- `CLOSED` - the account is permanently closed.

Account deactivation is only allowed when the account is active and has a zero balance.

Reactivation is allowed within seven days of deactivation. After this period, the account is considered closed.

### Transfers

Transfers are subject to business validations, including:

- The source and destination accounts must be different.
- The accounts must be eligible for the transaction.
- The source account must have sufficient funds.
- The transaction amount must respect the minimum and maximum limits.
- A valid four-digit transaction PIN must be provided.
- Deactivated or closed accounts cannot perform eligible transfer operations.
- Duplicate transfer requests are restricted within a short time window.

**Transfer limits:**

| Rule | Value |
|---|---:|
| Minimum transfer amount | R$ 0.01 |
| Maximum transfer amount | R$ 250,000.00 |
| Transaction PIN | 4 digits |
| Duplicate transfer protection window | 2 minutes |

## API

The backend exposes REST endpoints that communicate with the frontend using HTTP requests and JSON responses.

Main API capabilities include:

- Client registration
- Authentication
- Account data retrieval
- Balance inquiry
- Account statement
- Account deactivation
- Account reactivation
- Money transfers

### API Documentation

The API documentation is available through Swagger UI, allowing developers to inspect endpoints, request parameters, response formats, and interact with the API.

**Swagger UI:**  
https://banking-system-4pwt.onrender.com/swagger-ui/index.html

## Frontend Integration

The backend is integrated with a separately deployed frontend.

**Frontend Application:**  
https://oiink.netlify.app/entrar

The frontend communicates with the backend through REST endpoints. Cross-Origin Resource Sharing (CORS) is configured to allow the frontend to make requests to the API.

## Environment Configuration

The application supports different environments through Spring Boot configuration files.

| Configuration | Environment |
|---|---|
| `application.properties` | General application configuration |
| `application-dev.properties` | Local development |
| `application-prod.properties` | Production deployment |
| `application-test.properties` | Test environment |

Environment-specific configuration allows the application to use different database connections and settings depending on where it runs.

Sensitive configuration values should be provided through environment variables and should not be committed to the repository.

## Running Locally

### Prerequisites

- Java 25
- Maven
- Git
- IDE (IntelliJ IDEA recommended)

### 1. Clone the repository

```bash
git clone https://github.com/Esley-Bertoldo/banking-system.git
```

### 2. Navigate to the project directory

```bash
cd banking-system
```

### 3. Configure the environment

Configure the required database connection and application settings in the appropriate environment configuration file.

Make sure your database is available and the connection settings are properly configured.

### 4. Run the application

Using Maven:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

Alternatively, run the main application class through your IDE.

### 5. Access the API documentation

Once the application is running locally:

http://localhost:8080/swagger-ui/index.html

## Deployment

The backend is deployed on Render, with the database hosted separately.

**Production API:**  
https://banking-system-4pwt.onrender.com

The production environment uses its own configuration, keeping deployment settings separate from local development.

## Error Handling and Validation

The backend uses request validation and business-level validation to prevent invalid operations.

The application includes:

- DTO validation
- Business rule validation
- Custom exceptions
- Centralized exception handling
- Appropriate HTTP status codes
- Structured error responses

This approach helps keep controllers organized and provides consistent feedback when requests fail.

## Project Structure

```text
src/
├── main/
│   ├── java/
│   │   └── com/banco/sistema_bancario/
│   │       ├── controllers/
│   │       ├── services/
│   │       ├── repositories/
│   │        ├── entities/
│   │        ├── dtos/
│   │        ├── config/
│   │        ├── exceptions/
│   │        └── ...
│   │
│   └── resources/
│       ├── application.properties
│       ├── application-dev.properties
│       ├── application-prod.properties
│       └── application-test.properties
│
└── test/
```

The structure is organized around the application's responsibilities, supporting a modular and maintainable backend.

## Security Considerations

This project was developed for academic and learning purposes. It demonstrates backend architecture, REST API development, persistence, and business rule implementation, but it is **not intended for real financial transactions or production banking use**.

Some security features are not yet implemented, including:

- Spring Security
- JWT-based authentication and authorization
- Individual access control for protected resources
- Password hashing
- Transaction PIN hashing
- Automated unit and integration test coverage

These are important improvements planned for future development.

## Future Improvements

- Implement Spring Security
- Add JWT authentication and authorization
- Hash passwords and transaction PINs
- Improve access control and account ownership validation
- Expand automated testing with JUnit
- Improve monitoring and logging
- Enhance API security and reliability
- Expand transaction management and auditability

## Project Status

**Academic Project — Backend Development**

The backend is functional and deployed, with its core banking operations implemented. The project is still evolving, and additional security, testing, and reliability improvements are planned.

Developed as an academic project to practice backend development, REST APIs, layered architecture, persistence, business logic, and deployment.
