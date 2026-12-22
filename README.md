Bookstore REST API

A practice REST API for a bookstore, built with Java and Spring Boot. It lets clients read and add books, and manages users with secured access.

What I built
Books: get a book by its ID and add a new book.
Users: create a new user, with user data kept in its own database table.
Authentication: users log in with a username and password (HTTP Basic), and passwords are hashed with BCrypt.
Testing: automated tests that call the API the way a real client would.
How it works

A request passes through security first, then a controller, then a repository, which reads or writes the database.

SQL

Defines the database tables, including one for books and one for users. Usually found in src/main/resources/schema.sql.

Repository

The layer that talks to the database. The book repository finds and saves books, and the user repository saves and looks up users. Finding books by their owner (findByIdAndOwner, findByOwner) is part of the design for limiting who sees what.

Security config

Sets who can log in and what they may access. It uses HTTP Basic, hashes passwords with BCrypt, and currently has one in-memory user with the USER role.

Controllers

Receive HTTP requests and return responses. The book controller handles getting and adding books, and the user controller handles creating users.

Where the code lives

Java classes are in src/main/java/demo/bookstore, and tests are in src/test/java/demo/bookstore.

Testing

Tests use TestRestTemplate to send real HTTP requests, and cover things such as creating a user.

Planned checks for each role:

Action	Admin	User	Not logged in
Read a book	Allowed	Allowed	Rejected (401)
Add a book	Allowed	Forbidden (403)	Rejected (401)
Update a book	Allowed	Forbidden (403)	Rejected (401)
Delete a book	Allowed	Forbidden (403)	Rejected (401)
Tech stack
Java and Spring Boot
Spring Security
Spring Data JDBC
H2 database
What I'm working on
Updating books.
Role-based authorization: admins can add, update and delete books, while regular users can only read them.
