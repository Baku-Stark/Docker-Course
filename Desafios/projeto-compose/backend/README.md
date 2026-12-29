# API Template (Spring Boot 4)

## Overview

This project is a **production-ready API template** built with **Spring Boot 4**, designed to accelerate backend development with a robust and modern stack.

It includes authentication, authorization, database integration, and automatic API documentation out of the box.

---

## Tech Stack

* **Java 21**
* **Spring Boot 4**
* **Maven**
* **PostgreSQL**
* **Spring Data JPA**
* **Spring Security**
* **OAuth2 Authorization Server**
* **Spring Web (REST APIs)**
* **Lombok**
* **Springdoc OpenAPI (Swagger)**

---

## Features

### Authentication & Authorization

* Built-in **OAuth2 Authorization Server**
* Token-based authentication using **JWT**
* Secure endpoints with **Spring Security**

Spring Authorization Server provides standard OAuth2 endpoints such as token issuance, introspection, and revocation, allowing you to build a complete authentication system. ([Home][1])

---

### API Documentation

* Automatic API documentation with **OpenAPI 3**
* Interactive UI via **Swagger UI**
* Available endpoints:

  * `/v3/api-docs`
  * `/swagger-ui.html`

Springdoc automatically generates API documentation based on your controllers and annotations at runtime. ([OpenAPI 3 Library for spring-boot][2])

---

### Database Integration

* **PostgreSQL** as the primary database
* ORM powered by **Spring Data JPA**
* Easy repository abstraction and CRUD operations

---

### Developer Productivity

* **Lombok** reduces boilerplate code
* Clean layered architecture ready for scaling
* Pre-configured dependencies for rapid development

---

## Project Structure

```
api/src
├── main
│   ├── java/org/core/api
│   │   ├── ApiApplication.java
│   │   │
│   │   ├── application
│   │   │   ├── dto              # Data Transfer Objects
│   │   │   ├── exception        # Application-level exceptions
│   │   │   │   ├── NotFoundException.java
│   │   │   │   └── ValidationError.java
│   │   │   ├── mapper           # DTO ↔ Entity mapping
│   │   │   ├── service          # Business logic
│   │   │   └── utils
│   │   │       └── PasswordHasher.java  # Password hashing with pepper
│   │   │
│   │   ├── config
│   │   │   ├── JpaConfig.java
│   │   │   └── SwaggerConfig.java
│   │   │
│   │   ├── domain
│   │   │   ├── entity           # JPA entities
│   │   │   ├── model            # Domain models
│   │   │   └── repository       # Repository interfaces
│   │   │
│   │   ├── http
│   │   │   └── requests.http    # HTTP request samples (for testing)
│   │   │
│   │   ├── infrastructure
│   │   │   ├── persistance      # Database implementation details
│   │   │   └── security
│   │   │       └── SecurityConfig.java
│   │   │
│   │   └── presentation
│   │       ├── controller       # REST controllers
│   │       └── exception
│   │           ├── ErrorResponse.java
│   │           └── GlobalExceptionHandler.java
│   │
│   └── resources
│       ├── application.properties
│       ├── static
│       └── templates
│
└── test/java/org/core/api
    └── ApiApplicationTests.java
```

---

## Getting Started

### 1. Clone the project

```bash
git clone git@github.com:Baku-Stark/API_RESTFUL_TEMPLATE_1.git
cd api
```

### 2. Configure Environment Variables

This project **requires the following environment variables**:

```bash
ADMIN_CRED=<USERNAME>
ADMIN_PASSWORD=<ADMIN_PASSWORD>
DB_PASSWORD=<POSTGRES_PASSWORD>
DB_USER=postgres
PEPPER_SECRET=<YOUR_PEPPER_SECRET>
```

> **Description**

| Variable         | Description                                |
| ---------------- | ------------------------------------------ |
| `ADMIN_CRED`     | Admin username used for authentication     |
| `ADMIN_PASSWORD` | Admin password                             |
| `DB_USER`        | PostgreSQL username                        |
| `DB_PASSWORD`    | PostgreSQL password                        |
| `PEPPER_SECRET`  | Secret used to strengthen password hashing |

### 3. Run PostgreSQL

Make sure PostgreSQL is running locally or via Docker:

```bash
docker run --name postgres -e POSTGRES_PASSWORD=<POSTGRES_PASSWORD> -p 5432:5432 -d postgres
```

### 4. Run the application

```bash
./mvnw spring-boot:run
```

---

## Security Notes

* Passwords should be hashed using a **pepper + salt strategy**
* Never expose `PEPPER_SECRET`
* Use environment variables or secret managers in production

---

## API Access

* Base URL: `http://localhost:8080/api/v1`
* Swagger UI: `http://localhost:8080/api/v1/swagger-ui.html`

---

## Example: Get Access Token

Example using client credentials flow:

```bash
curl -X POST http://localhost:8080/oauth2/token -u client-id:client-secret -d "grant_type=client_credentials"
```

This returns a JWT access token that can be used to access protected endpoints.

> [!NOTE]
>
> I will work on this part.

---

## Future Improvements

* Role-based access control (RBAC)
* Refresh token support
* Docker Compose setup
* CI/CD pipeline
* Test coverage (JUnit + Testcontainers)

---

## Contributing

Feel free to open issues or submit pull requests to improve this template.

---

## License

MIT License

