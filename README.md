# Library Management System (Spring Boot)

[![ci](https://github.com/Ayush0612005/library-management-system-springboot/actions/workflows/ci.yml/badge.svg)](https://github.com/Ayush0612005/library-management-system-springboot/actions/workflows/ci.yml)

A REST API for a small library: books, students, and issuing and returning books. It is the Spring Boot successor to
my [JDBC version](https://github.com/Ayush0612005/Library-Management-System-Java-JDBC) of the same system.

![Swagger UI listing the API's endpoints](docs/images/swagger-home.png)

## What it does

- **Books and students:** create, list, update and delete, with input validation.
- **Issue and return:** issuing marks a book as unavailable, and returning it makes it available again. A book that is
  already issued cannot be issued twice.
- **Clear errors:** a global exception handler covers missing books, students and issue records.
- **Protected endpoints:** everything except login and the API docs needs a JWT.

## Stack

| Part | Built with |
| --- | --- |
| Language and framework | Java 21, Spring Boot 3.5 |
| Security | Spring Security, JWT (JJWT) |
| Data | MySQL, Spring Data JPA, Hibernate |
| API docs | springdoc-openapi (Swagger UI) |

## API

| Area | Endpoints |
| --- | --- |
| Authentication | `POST /auth/login` |
| Books | `GET`, `POST /books` · `GET`, `PUT`, `DELETE /books/{id}` |
| Students | `GET`, `POST /students` · `GET`, `PUT`, `DELETE /students/{id}` |
| Issues | `POST /issues` · `PUT /issues/{id}/return` |

Log in with the admin account you set below, then send the token as `Authorization: Bearer <token>`:

```json
{ "username": "admin", "password": "<ADMIN_PASSWORD>" }
```

This is a learning project with a single admin account and no user registration.

<details>
<summary><b>Screenshots</b></summary>
<br>

| Login | Protected endpoint | Database tables |
| --- | --- | --- |
| ![Login request returning a JWT](docs/images/jwt-login.png) | ![Protected endpoint called with a token](docs/images/protected-api.png) | ![MySQL tables](docs/images/mysql-tables.png) |

</details>

## Run it locally

You need JDK 21 and MySQL.

```bash
git clone https://github.com/Ayush0612005/library-management-system-springboot.git
cd library-management-system-springboot
mysql -u root -p -e "CREATE DATABASE library_management"
```

Set these environment variables:

| Variable | Value |
| --- | --- |
| `DB_USERNAME`, `DB_PASSWORD` | your MySQL login (the user defaults to `root`) |
| `JWT_SECRET` | a signing key of at least 32 characters |
| `ADMIN_USERNAME`, `ADMIN_PASSWORD` | the login for the API (the user defaults to `admin`) |

```bash
./mvnw spring-boot:run          # Windows: .\mvnw.cmd spring-boot:run
```

Swagger UI is then at <http://localhost:8080/swagger-ui/index.html>.

## Tests

```bash
./mvnw test
```

The tests log in and call a protected endpoint on real MySQL, which must be running. CI runs them on every push.
