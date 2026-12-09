# Bookstore REST API

A simple REST API for managing books, built with **Spring Boot**, **Spring Data JDBC** and an in-memory **H2** database. It includes integration tests written with `TestRestTemplate`.

## Tech stack

- Java
- Spring Boot (Spring Web, Spring Data JDBC)
- H2 in-memory database
- JUnit 5, AssertJ, JsonPath
- Maven

## Features

- Get a book by id (`200 OK` or `404 Not Found`)
- Create a new book (`201 Created` with a `Location` header)
- Database tables and test data loaded automatically at startup
- Integration tests for the found, not found and create cases

## Endpoints

| Method | URL | Description | Success | Errors |
|---|---|---|---|---|
| GET | `/books/{id}` | Get one book by id | `200 OK` | `404 Not Found` |
| POST | `/books` | Create a new book | `201 Created` | |

### Example: get a book

```
GET /books/1
```

```json
{
  "id": 1,
  "title": "Game of Thrones",
  "author": "George R.R. Martin"
}
```

### Example: create a book

```
POST /books
Content-Type: application/json
```

```json
{
  "title": "Dune",
  "author": "Frank Herbert"
}
```

Response:

```
201 Created
Location: http://localhost:8080/books/4
```

Do not send an `id` in the request. The database generates it.

## Project structure

```
src/
├── main/
│   ├── java/demo/bookstore/
│   │   ├── Book.java
│   │   ├── BookRepository.java
│   │   ├── BookStoreController.java
│   │   └── BookstoreApplication.java
│   └── resources/
│       ├── schema.sql
│       └── data.sql
└── test/
    └── java/demo/bookstore/
        └── BookstoreApplicationTests.java
```

## Getting started

### Requirements

- JDK (the version set in `pom.xml`)
- Maven (or use the included wrapper)

### Run the application

```bash
git clone https://github.com/YassinNasrallah/bookstore-rest-api.git
cd bookstore-rest-api
./mvnw spring-boot:run
```

On Windows use `mvnw.cmd spring-boot:run`.

The API runs on `http://localhost:8080`.

### Run the tests

```bash
./mvnw test
```

## What I learned

- Building REST endpoints with `@RestController`, `@GetMapping` and `@PostMapping`
- Returning correct HTTP status codes (200, 201, 404)
- Using Spring Data JDBC repositories (`CrudRepository`)
- Writing integration tests with `TestRestTemplate` and JsonPath
- Debugging a case-sensitive table name issue (`@Table("BOOKS")`) and an H2 identity column collision

## Author

Yassin Nasrallah: [GitHub](https://github.com/YassinNasrallah)
