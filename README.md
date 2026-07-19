# Blog API

RESTful backend API for a blogging platform built with Spring Boot.

The application provides user authentication, blog post management, comments, categories, tags, dynamic filtering, and pagination.

---

## Tech Stack

- Java 26
- Spring Boot 4
- Spring Security
- JWT Authentication
- Spring Data JPA / Hibernate
- PostgreSQL
- MapStruct
- Maven
- Lombok

---

## Features

- JWT based authentication
- User registration and login
- User management
- Category CRUD operations
- Post CRUD operations
- Comment CRUD operations
- Many-to-many tag management
- Dynamic search using JPA Specifications
- Slice pagination for comments
- DTO mapping using MapStruct
- Bean validation
- Global exception handling
- Entity auditing (`createdAt`, `updatedAt`)

---

## Domain Model

```mermaid
erDiagram

USER ||--o{ POST : creates
USER ||--o{ COMMENT : writes

CATEGORY ||--o{ POST : contains

POST ||--o{ COMMENT : has
POST }o--o{ TAG : tagged_with


USER {
    UUID id
    String username
    String email
}

POST {
    UUID id
    String title
    String content
    PostStatus status
    Integer readingTime
}

COMMENT {
    UUID id
    String content
}

CATEGORY {
    UUID id
    String name
}

TAG {
    UUID id
    String name
}
```

---

## Design

- Feature-based package organization
- DTO based API layer
- MapStruct for entity mapping
- Spring Data JPA repositories
- JPA Specifications for dynamic queries
- JWT based stateless authentication
- Spring Data Auditing for entity timestamps

---

## API Overview

### Authentication

```
POST /api/v1/auth/register
POST /api/v1/auth/login
```

### Posts

```
POST   /api/v1/posts
GET    /api/v1/posts
GET    /api/v1/posts/{id}
PUT    /api/v1/posts/{id}
DELETE /api/v1/posts/{id}
```

### Comments

```
POST   /api/v1/posts/{postId}/comments
GET    /api/v1/posts/{postId}/comments
PUT    /api/v1/comments/{id}
DELETE /api/v1/comments/{id}
```

---

## Running Locally

### Clone

```bash
git clone https://github.com/riseupcoder/blog-api
cd blog-api/
```

### Configure Database

Create `application.properties`:

```properties
spring.datasource.url=
spring.datasource.username=
spring.datasource.password=

jwt.secret=
```

### Run

```bash
docker compose up -d

./mvnw spring-boot:run
```

---

## Future Improvements

- Role based authorization
- Refresh token support
- OpenAPI documentation
- Automated testing
