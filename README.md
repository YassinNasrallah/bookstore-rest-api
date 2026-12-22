# Bookstore REST API

A backend application built with **Java and Spring Boot** to manage a bookstore through a RESTful API. The project focuses on backend development fundamentals, including REST architecture, database integration, authentication, role-based authorization, and automated integration testing.

## Key Features

- **Book Management:** Retrieve books by ID and create new book records.
- **User Management:** Register users and store their information in a dedicated database table.
- **Authentication:** Secure API endpoints using HTTP Basic authentication.
- **Password Security:** Hash user passwords using BCrypt instead of storing them in plain text.
- **Role-Based Authorization:** Control access to book operations based on user roles.
- **Integration Testing:** Test API endpoints through HTTP requests using `TestRestTemplate`.

## Architecture

The application follows a layered architecture that separates responsibilities and makes the code easier to maintain and extend.

A typical request follows this flow:

`HTTP Request → Spring Security → Controller → Repository → Database`

### Database

Uses an H2 relational database with SQL schema definitions in `src/main/resources/schema.sql`.

The database contains dedicated tables for books and users.

### Repository Layer

Uses **Spring Data JDBC** to handle database operations.

- `BookRepository`: Handles book persistence and retrieval.


The repository also includes owner-based query methods such as `findByIdAndOwner` and `findByOwner` to support resource ownership and access control.

### Security Configuration

Spring Security handles authentication and authorization.

- HTTP Basic authentication.
- BCrypt password encoding.
- Role-based access restrictions.
- In-memory user configuration for development and testing.

### Controller Layer

Controllers expose the application's REST endpoints and handle incoming HTTP requests.

- `BookStoreController`: Handles book-related operations.

## Security & Authorization

The intended access-control policy is:

| Operation | ADMIN | USER | Unauthenticated |
|---|---|---|---|
| Read a book | Allowed | Allowed | 401 Unauthorized |
| Create a book | Allowed | 403 Forbidden | 401 Unauthorized |
| Update a book | Allowed | 403 Forbidden | 401 Unauthorized |
| Delete a book | Allowed | 403 Forbidden | 401 Unauthorized |

## Testing

Integration tests use Spring Boot's `TestRestTemplate` to interact with the application through HTTP requests.

The tests verify:

- Successful API requests.
- Authentication with valid credentials.
- Access restrictions based on user roles.
- Expected HTTP response statuses, including `200`, `201`, `401`, `403`, and `404`.

## Technology Stack

- **Language:** Java
- **Framework:** Spring Boot
- **Security:** Spring Security
- **Database Access:** Spring Data JDBC
- **Database:** H2
- **Testing:** JUnit 5, AssertJ, TestRestTemplate
- **Build Tool:** Maven

## Project Structure

```text
src/
├── main/
│   ├── java/demo/bookstore/
│   │   ├── controller/
│   │   ├── repository/
│   │   ├── security/
│   │   └── ...
│   └── resources/
│       └── schema.sql
└── test/
    └── java/demo/bookstore/
```

## Current Development Goals

- Complete book update functionality.
- Finalize role-based authorization.
- Expand integration test coverage.
- Improve resource ownership and access control.
